package frame;

import biletIslemleri.*;
import javax.swing.*;
import javax.swing.table.*;
import javax.swing.event.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
import java.util.ArrayList;

/**
 * Uygun Biletleri Görüntüleme - Geliştirilmiş UI
 */
public class Uygun_Bilet_Goruntuleme_Sayfasi extends JFrame {

    private JTable tablo;
    private TableRowSorter<DefaultTableModel> sorter;
    private JTextField aramaField;
    private List<FiyatOkuyucu.Guzergah> filtreli; // Sınıf seviyesine taşıdık

    public Uygun_Bilet_Goruntuleme_Sayfasi() {
        Color anaRenk = TemaYonetici.getAnaRenk();
        Color arkaplan = TemaYonetici.getArkaplanRenk();
        Color yaziRenk = TemaYonetici.getYaziRenk();
        Color panelRenk = TemaYonetici.getPanelRenk();
        Color borderRenk = TemaYonetici.getBorderRenk();

        setTitle("Uygun Biletler");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(950, 750);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(arkaplan);

        Yolcu yolcu = Bilet_Alim_Sayfasi.getAktifYolcu();
        String nereden = (yolcu != null && yolcu.getNereden() != null) ? yolcu.getNereden() : "";
        String nereye = (yolcu != null && yolcu.getNereye() != null) ? yolcu.getNereye() : "";

        // Üst başlık
        JPanel ustPanel = new JPanel(new BorderLayout());
        ustPanel.setBackground(anaRenk);
        ustPanel.setPreferredSize(new Dimension(950, 50));
        
        String baslikText = nereden.isEmpty() ? "Uygun Biletler" : nereden + " → " + nereye;
        JLabel baslik = new JLabel(baslikText, SwingConstants.CENTER);
        baslik.setFont(new Font("SansSerif", Font.BOLD, 17));
        baslik.setForeground(Color.WHITE);
        ustPanel.add(baslik, BorderLayout.CENTER);
        
        JPanel darkPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 5, 5));
        darkPanel.setOpaque(false);
        darkPanel.add(TemaYonetici.createDarkModeButton(this));
        ustPanel.add(darkPanel, BorderLayout.EAST);
        
        mainPanel.add(ustPanel, BorderLayout.NORTH);

        // İçerik paneli
        JPanel contentPanel = new JPanel(new BorderLayout(10, 8));
        contentPanel.setBackground(arkaplan);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(10, 15, 8, 15));

        // Üst bilgi ve arama
        JPanel ustBilgiPanel = new JPanel(new BorderLayout());
        ustBilgiPanel.setBackground(arkaplan);
        
        // Yolcu bilgisi
        if (yolcu != null && yolcu.getIsim() != null) {
            JLabel yolcuBilgi = new JLabel("Yolcu: " + yolcu.getIsim() + " " + yolcu.getSoyisim() + " | " + yolcu.biletTuru());
            yolcuBilgi.setFont(new Font("SansSerif", Font.PLAIN, 12));
            yolcuBilgi.setForeground(yaziRenk);
            ustBilgiPanel.add(yolcuBilgi, BorderLayout.WEST);
        }

        // Arama paneli
        JPanel aramaPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        aramaPanel.setBackground(arkaplan);
        
        JLabel aramaLabel = new JLabel("Ara:");
        aramaLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
        aramaLabel.setForeground(yaziRenk);
        
        aramaField = new JTextField(15);
        aramaField.setFont(new Font("SansSerif", Font.PLAIN, 12));
        aramaField.setBackground(panelRenk);
        aramaField.setForeground(yaziRenk);
        aramaField.setCaretColor(yaziRenk);
        aramaField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(borderRenk),
            BorderFactory.createEmptyBorder(3, 6, 3, 6)
        ));
        
        JButton temizleBtn = new JButton("X");
        temizleBtn.setFont(new Font("SansSerif", Font.BOLD, 11));
        temizleBtn.setPreferredSize(new Dimension(30, 24));
        temizleBtn.setBackground(panelRenk);
        temizleBtn.setForeground(yaziRenk);
        temizleBtn.setBorder(BorderFactory.createLineBorder(borderRenk));
        temizleBtn.setFocusPainted(false);
        temizleBtn.addActionListener(e -> { aramaField.setText(""); sorter.setRowFilter(null); });
        
        aramaPanel.add(aramaLabel);
        aramaPanel.add(aramaField);
        aramaPanel.add(temizleBtn);
        ustBilgiPanel.add(aramaPanel, BorderLayout.EAST);
        
        contentPanel.add(ustBilgiPanel, BorderLayout.NORTH);

        // Tablo modeli
        DefaultTableModel model = new DefaultTableModel(
            new String[]{"Firma", "Saat", "Fiyat (TL)", "İndirimli (TL)", "Kapasite", "Boş"}, 0
        ) {
            public boolean isCellEditable(int r, int c) { return false; }
            public Class<?> getColumnClass(int c) { 
                if (c == 2 || c == 3) return Double.class;
                if (c == 4 || c == 5) return Integer.class;
                return String.class; 
            }
        };

        // Verileri yükle
        List<FiyatOkuyucu.Guzergah> guzergahlar = FiyatOkuyucu.okuVeSirala();
        double indirim = 0;
        if (yolcu != null && yolcu.getBilet() instanceof indirimOranı) {
            indirim = ((indirimOranı) yolcu.getBilet()).oran() / 100.0;
        }

        filtreli = new ArrayList<>(); // Initialize class field
        for (FiyatOkuyucu.Guzergah g : guzergahlar) {
            if (nereden.isEmpty() || nereye.isEmpty() || 
                (sehirEslestir(g.getNereden(), nereden) && sehirEslestir(g.getNereye(), nereye))) {
                filtreli.add(g);
            }
        }

        // Eşleşme yoksa dinamik seferler oluştur (her şehir kombinasyonu için en az 3 sefer)
        if (filtreli.isEmpty() && !nereden.isEmpty() && !nereye.isEmpty()) {
            String[] firmalar = {"Yıldız Express", "Mavi Yolcu", "Başkent Turizm", "Altın Yol"};
            String[] saatler = {"08:00", "12:00", "16:00", "20:00"};
            // Fiyat şehir isimlerinin uzunluğuna göre hesapla (uzak şehirler için yüksek fiyat simülasyonu)
            int bazFiyat = 250 + (nereden.length() + nereye.length()) * 10;
            for (int i = 0; i < 4; i++) {
                int fiyat = bazFiyat + i * 30;
                int kapasite = 40 + i * 2;
                int dolu = 10 + i * 5;
                FiyatOkuyucu.Guzergah yeniSefer = new FiyatOkuyucu.Guzergah(nereden, nereye, fiyat, firmalar[i], saatler[i], kapasite, dolu);
                filtreli.add(yeniSefer);
                // Cache'e ekle (dosyaya yazılabilir olması için)
                FiyatOkuyucu.seferEkle(yeniSefer);
            }
            // Yeni seferleri dosyaya kaydet
            FiyatOkuyucu.dosyayaYaz();
        }

        final double finalIndirim = indirim;
        for (FiyatOkuyucu.Guzergah g : filtreli) {
            model.addRow(new Object[]{
                g.getFirma(), 
                g.getSaat(), 
                g.getFiyat(), 
                g.getFiyat() * (1 - finalIndirim), 
                g.getKapasite(), 
                g.getBosKoltuk()
            });
        }

        // Tablo oluştur
        tablo = new JTable(model);
        tablo.setFont(new Font("SansSerif", Font.PLAIN, 12));
        tablo.setRowHeight(28);
        tablo.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tablo.setBackground(panelRenk);
        tablo.setForeground(yaziRenk);
        tablo.setGridColor(borderRenk);
        tablo.setSelectionBackground(anaRenk);
        tablo.setSelectionForeground(Color.WHITE);
        
        // Tablo başlığı
        JTableHeader header = tablo.getTableHeader();
        header.setBackground(anaRenk);
        header.setForeground(Color.WHITE);
        header.setFont(new Font("SansSerif", Font.BOLD, 12));
        header.setPreferredSize(new Dimension(header.getWidth(), 32));
        
        // Sıralama
        sorter = new TableRowSorter<>(model);
        tablo.setRowSorter(sorter);
        
        aramaField.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { ara(); }
            public void removeUpdate(DocumentEvent e) { ara(); }
            public void changedUpdate(DocumentEvent e) { ara(); }
        });

        // Fiyat sütunları renderer
        DefaultTableCellRenderer fiyatRenderer = new DefaultTableCellRenderer() {
            public Component getTableCellRendererComponent(JTable t, Object v, boolean sel, boolean foc, int r, int c) {
                Component comp = super.getTableCellRendererComponent(t, v, sel, foc, r, c);
                if (v instanceof Double) {
                    setText(String.format("%.2f", (Double) v));
                }
                if (!sel) {
                    comp.setBackground(panelRenk);
                    comp.setForeground(c == 3 ? new Color(39, 174, 96) : yaziRenk);
                }
                setHorizontalAlignment(SwingConstants.CENTER); // Ortalandı
                return comp;
            }
        };
        tablo.getColumnModel().getColumn(2).setCellRenderer(fiyatRenderer);
        tablo.getColumnModel().getColumn(3).setCellRenderer(fiyatRenderer);
        
        // Boş koltuk renderer
        DefaultTableCellRenderer bosRenderer = new DefaultTableCellRenderer() {
            public Component getTableCellRendererComponent(JTable t, Object v, boolean sel, boolean foc, int r, int c) {
                Component comp = super.getTableCellRendererComponent(t, v, sel, foc, r, c);
                if (!sel) {
                    comp.setBackground(panelRenk);
                    if (v instanceof Integer) {
                        int bos = (Integer) v;
                        if (bos == 0) {
                            comp.setForeground(Color.RED);
                            setText("DOLU");
                        } else if (bos < 10) {
                            comp.setForeground(new Color(230, 126, 34));
                        } else {
                            comp.setForeground(new Color(39, 174, 96));
                        }
                    }
                }
                setHorizontalAlignment(SwingConstants.CENTER); // Zaten ortalıydı, korundu
                return comp;
            }
        };
        tablo.getColumnModel().getColumn(5).setCellRenderer(bosRenderer);

        // Genel renderer
        DefaultTableCellRenderer genelRenderer = new DefaultTableCellRenderer() {
            public Component getTableCellRendererComponent(JTable t, Object v, boolean sel, boolean foc, int r, int c) {
                Component comp = super.getTableCellRendererComponent(t, v, sel, foc, r, c);
                if (!sel) {
                    comp.setBackground(panelRenk);
                    comp.setForeground(yaziRenk);
                }
                setHorizontalAlignment(SwingConstants.CENTER); // Ortalandı
                return comp;
            }
        };
        tablo.getColumnModel().getColumn(0).setCellRenderer(genelRenderer);
        tablo.getColumnModel().getColumn(1).setCellRenderer(genelRenderer);
        tablo.getColumnModel().getColumn(4).setCellRenderer(genelRenderer);

        // Sütun genişlikleri
        tablo.getColumnModel().getColumn(0).setPreferredWidth(130);
        tablo.getColumnModel().getColumn(1).setPreferredWidth(60);
        tablo.getColumnModel().getColumn(2).setPreferredWidth(80);
        tablo.getColumnModel().getColumn(3).setPreferredWidth(90);
        tablo.getColumnModel().getColumn(4).setPreferredWidth(70);
        tablo.getColumnModel().getColumn(5).setPreferredWidth(60);

        if (tablo.getRowCount() > 0) tablo.setRowSelectionInterval(0, 0);

        JScrollPane scroll = new JScrollPane(tablo);
        scroll.setBorder(BorderFactory.createLineBorder(borderRenk));
        scroll.getViewport().setBackground(panelRenk);
        contentPanel.add(scroll, BorderLayout.CENTER);

        // Alt panel
        JPanel altPanel = new JPanel(new BorderLayout());
        altPanel.setBackground(arkaplan);
        altPanel.setBorder(BorderFactory.createEmptyBorder(8, 0, 0, 0));
        
        JLabel bilgiLabel = new JLabel(filtreli.size() + " sefer bulundu");
        bilgiLabel.setFont(new Font("SansSerif", Font.ITALIC, 11));
        bilgiLabel.setForeground(yaziRenk);
        altPanel.add(bilgiLabel, BorderLayout.WEST);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        btnPanel.setBackground(arkaplan);
        
        JButton geriBtn = createButton("Geri", false, anaRenk, panelRenk, yaziRenk, borderRenk);
        geriBtn.addActionListener(e -> { new Bilet_Alim_Sayfasi().setVisible(true); dispose(); });
        
        JButton secBtn = createButton("Bu Seferi Seç", true, anaRenk, panelRenk, yaziRenk, borderRenk);
        secBtn.setPreferredSize(new Dimension(120, 32));
        secBtn.addActionListener(e -> seferSec());
        
        btnPanel.add(geriBtn);
        btnPanel.add(secBtn);
        altPanel.add(btnPanel, BorderLayout.EAST);
        contentPanel.add(altPanel, BorderLayout.SOUTH);

        mainPanel.add(contentPanel, BorderLayout.CENTER);
        mainPanel.add(new NavigasyonPanel(this, 3), BorderLayout.SOUTH);
        setContentPane(mainPanel);

        getRootPane().registerKeyboardAction(e -> { new Bilet_Alim_Sayfasi().setVisible(true); dispose(); },
            KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0), JComponent.WHEN_IN_FOCUSED_WINDOW);
        getRootPane().registerKeyboardAction(e -> seferSec(),
            KeyStroke.getKeyStroke(KeyEvent.VK_ENTER, 0), JComponent.WHEN_IN_FOCUSED_WINDOW);
    }

    private void seferSec() {
        int row = tablo.getSelectedRow();
        if (row >= 0) {
            int modelRow = tablo.convertRowIndexToModel(row);
            // filtreli listesi ile model satırları birebir örtüşmelidir.
            // Bu nedenle yukarıdaki model oluşturma sırasında filtreli listesini kullandık.
            // Model satır indeksi == filtreli listesindeki indeksi (çünkü model.addRow sırayla yapıldı)
            
            FiyatOkuyucu.Guzergah secilen = filtreli.get(modelRow);
            
            if (secilen.getBosKoltuk() == 0) {
                UyariDialog.uyari(this, "Bu sefer dolu!\nLütfen başka bir sefer seçin.", "Sefer Dolu");
            } else {
                Yolcu aktifYolcu = Bilet_Alim_Sayfasi.getAktifYolcu();
                aktifYolcu.setSecilenSefer(secilen);
                aktifYolcu.setSaat(secilen.getSaat()); // Seçilen seferin saatini yolcuya ata
                NavigasyonPanel.biletSecildi();
                new Odeme_Yontemi_Secimi().setVisible(true); 
                dispose();
            }
        } else {
            UyariDialog.uyari(this, "Lütfen bir sefer seçin.", "Sefer Seçilmedi");
        }
    }

    private void ara() {
        String t = aramaField.getText().trim();
        sorter.setRowFilter(t.isEmpty() ? null : RowFilter.regexFilter("(?i)" + t));
    }

    private JButton createButton(String text, boolean primary, Color ana, Color panel, Color yazi, Color border) {
        JButton btn = new JButton(text);
        btn.setPreferredSize(new Dimension(85, 32));
        btn.setFont(new Font("SansSerif", primary ? Font.BOLD : Font.PLAIN, 12));
        btn.setBackground(primary ? ana : panel);
        btn.setForeground(primary ? Color.WHITE : yazi);
        btn.setBorder(primary ? BorderFactory.createEmptyBorder() : BorderFactory.createLineBorder(border));
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    private boolean sehirEslestir(String s1, String s2) {
        if (s1 == null || s2 == null) return false;
        // Türkçe karakterleri ASCII'ye dönüştür (büyük ve küçük harfler)
        String n1 = turkceNormalize(s1);
        String n2 = turkceNormalize(s2);
        return n1.equals(n2) || n1.contains(n2) || n2.contains(n1);
    }

    private String turkceNormalize(String s) {
        return s.toLowerCase()
                .replace("ı", "i")
                .replace("İ", "i")
                .replace("ğ", "g")
                .replace("Ğ", "g")
                .replace("ü", "u")
                .replace("Ü", "u")
                .replace("ş", "s")
                .replace("Ş", "s")
                .replace("ö", "o")
                .replace("Ö", "o")
                .replace("ç", "c")
                .replace("Ç", "c");
    }

    public static void main(String[] args) { 
        SwingUtilities.invokeLater(() -> new Uygun_Bilet_Goruntuleme_Sayfasi().setVisible(true)); 
    }
}
