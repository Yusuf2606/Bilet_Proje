package frame;

import biletIslemleri.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

/**
 * Bilet Bilgilerini Görüntüleme - Progress bar ve dosya kayıt ile anket
 */
public class Bilet_Bilgilerini_Goruntuleme extends JFrame {

    private String biletNo = "";
    private JLabel kayanYazi;
    private javax.swing.Timer kayanTimer;
    private int kayanX = 0;
    private JPanel anketPanel;
    private JToggleButton anketToggle;
    private JProgressBar puanBar;
    private JLabel puanLabel;
    private Map<String, ButtonGroup> soruGruplari = new LinkedHashMap<>();

    public Bilet_Bilgilerini_Goruntuleme() {
        this("", "");
    }

    public Bilet_Bilgilerini_Goruntuleme(String odemeYontemi) {
        this(odemeYontemi, "");
    }

    public Bilet_Bilgilerini_Goruntuleme(String odemeYontemi, String biletNo) {
        this.biletNo = biletNo;
        
        Color anaRenk = TemaYonetici.getAnaRenk();
        Color arkaplan = TemaYonetici.getArkaplanRenk();
        Color yaziRenk = TemaYonetici.getYaziRenk();
        Color panelRenk = TemaYonetici.getPanelRenk();
        Color borderRenk = TemaYonetici.getBorderRenk();
        Color basariRenk = TemaYonetici.getBasariRenk();

        setTitle("Bilet Özeti");
        setSize(950, 750);
        setResizable(false);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(arkaplan);

        // Üst başlık
        JPanel ustPanel = new JPanel(new BorderLayout());
        ustPanel.setBackground(basariRenk);
        ustPanel.setPreferredSize(new Dimension(950, 55));
        JLabel baslik = new JLabel("Biletiniz Hazır", SwingConstants.CENTER);
        baslik.setFont(new Font("SansSerif", Font.BOLD, 19));
        baslik.setForeground(Color.WHITE);
        ustPanel.add(baslik, BorderLayout.CENTER);
        
        JPanel darkPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 5, 5));
        darkPanel.setOpaque(false);
        darkPanel.add(TemaYonetici.createDarkModeButton(this));
        ustPanel.add(darkPanel, BorderLayout.EAST);
        
        mainPanel.add(ustPanel, BorderLayout.NORTH);

        // İçerik
        JPanel contentPanel = new JPanel(null);
        contentPanel.setBackground(arkaplan);

        // Kayan yazı
        JPanel kayanPanel = new JPanel(null);
        kayanPanel.setBounds(0, 5, 950, 25);
        kayanPanel.setBackground(new Color(231, 76, 60));
        
        kayanYazi = new JLabel("Lütfen kalkış saatinizden en az 30 dakika önce terminalde olunuz!");
        kayanYazi.setFont(new Font("SansSerif", Font.BOLD, 12));
        kayanYazi.setForeground(Color.WHITE);
        kayanYazi.setBounds(950, 3, 500, 20);
        kayanPanel.add(kayanYazi);
        contentPanel.add(kayanPanel);
        
        kayanX = 950;
        kayanTimer = new javax.swing.Timer(30, e -> {
            kayanX -= 2;
            if (kayanX < -500) kayanX = 950;
            kayanYazi.setBounds(kayanX, 3, 500, 20);
        });
        kayanTimer.start();

        // Bilet kutusu
        JPanel biletPanel = new JPanel(null);
        biletPanel.setBounds(190, 45, 570, 175); // Ortalandı
        biletPanel.setBackground(panelRenk);
        biletPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(borderRenk),
            BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));

        Yolcu yolcu = Bilet_Alim_Sayfasi.getAktifYolcu();
        int y = 5;
        
        if (!biletNo.isEmpty()) {
            JLabel noLabel = new JLabel("Bilet No: " + biletNo);
            noLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
            noLabel.setForeground(basariRenk);
            noLabel.setBounds(15, y, 400, 24);
            biletPanel.add(noLabel);
            y += 26;
        }
        
        if (yolcu != null && yolcu.getIsim() != null) {
            addBilgiSatiri(biletPanel, "Yolcu:", yolcu.getIsim() + " " + yolcu.getSoyisim(), y, yaziRenk); y += 24;
            addBilgiSatiri(biletPanel, "Güzergah:", yolcu.getNereden() + " → " + yolcu.getNereye(), y, yaziRenk); y += 24;
            addBilgiSatiri(biletPanel, "Tarih:", yolcu.getTarih(), y, yaziRenk); y += 24;
            addBilgiSatiri(biletPanel, "Saat:", yolcu.getSaat(), y, yaziRenk); y += 24;
            addBilgiSatiri(biletPanel, "Bilet Türü:", yolcu.biletTuru(), y, yaziRenk); y += 24;
            
            // Ücreti seçilen sefere göre hesapla
            double fiyat = 0;
            if (yolcu.getSecilenSefer() != null) {
                fiyat = yolcu.getSecilenSefer().getFiyat();
                // İndirim uygula
                if (yolcu.getBilet() instanceof indirimOranı) {
                    double indirimOrani = ((indirimOranı) yolcu.getBilet()).oran() / 100.0;
                    fiyat = fiyat * (1 - indirimOrani);
                }
            }
            addBilgiSatiri(biletPanel, "Ücret:", String.format("%.2f TL", fiyat), y, yaziRenk);
        }
        contentPanel.add(biletPanel);

        // Anket Toggle Butonu
        anketToggle = new JToggleButton("Anketi Göster");
        anketToggle.setBounds(400, 230, 150, 28); // Ortalandı
        anketToggle.setFont(new Font("SansSerif", Font.BOLD, 12));
        anketToggle.setBackground(anaRenk);
        anketToggle.setForeground(Color.WHITE);
        anketToggle.setFocusPainted(false);
        anketToggle.setCursor(new Cursor(Cursor.HAND_CURSOR));
        anketToggle.setBorder(BorderFactory.createEmptyBorder());
        anketToggle.addActionListener(e -> {
            if (anketToggle.isSelected()) {
                anketToggle.setText("Anketi Gizle");
                anketPanel.setVisible(true);
            } else {
                anketToggle.setText("Anketi Göster");
                anketPanel.setVisible(false);
            }
        });
        contentPanel.add(anketToggle);

        // Anket Paneli
        anketPanel = new JPanel(null);
        anketPanel.setBounds(190, 265, 570, 320); // Ortalandı
        anketPanel.setBackground(panelRenk);
        anketPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(borderRenk),
            "Hizmet Değerlendirmesi Anketi", 
            javax.swing.border.TitledBorder.LEFT, 
            javax.swing.border.TitledBorder.TOP,
            new Font("SansSerif", Font.BOLD, 12), 
            yaziRenk
        ));
        anketPanel.setVisible(false);

        // Anket soruları
        String[] sorular = {
            "Genel memnuniyet",
            "Firma çeşitliliği",
            "Fiyat uygunluğu",
            "İndirim oranları",
            "Bilet alma kolaylığı"
        };
        
        String[] secenekler = {"Çok İyi", "İyi", "Orta", "Kötü"};
        int[] puanlar = {100, 75, 50, 25}; // Her seçeneğin puanı
        
        int soruY = 22;
        for (String soru : sorular) {
            JLabel soruLabel = new JLabel(soru + ":");
            soruLabel.setFont(new Font("SansSerif", Font.PLAIN, 11));
            soruLabel.setForeground(yaziRenk);
            soruLabel.setBounds(15, soruY, 130, 18);
            anketPanel.add(soruLabel);
            
            ButtonGroup group = new ButtonGroup();
            soruGruplari.put(soru, group);
            
            int radioX = 150;
            for (int i = 0; i < secenekler.length; i++) {
                JRadioButton radio = new JRadioButton(secenekler[i]);
                radio.setBounds(radioX, soruY, 85, 18);
                radio.setFont(new Font("SansSerif", Font.PLAIN, 10));
                radio.setBackground(panelRenk);
                radio.setForeground(yaziRenk);
                radio.setFocusPainted(false);
                radio.setActionCommand(String.valueOf(puanlar[i]));
                radio.addActionListener(e -> puanGuncelle());
                group.add(radio);
                anketPanel.add(radio);
                radioX += 90;
            }
            soruY += 28;
        }

        // Puan Progress Bar
        JLabel puanBaslik = new JLabel("Verdiğiniz Puan:");
        puanBaslik.setFont(new Font("SansSerif", Font.BOLD, 11));
        puanBaslik.setForeground(yaziRenk);
        puanBaslik.setBounds(15, soruY + 8, 120, 18);
        anketPanel.add(puanBaslik);

        puanBar = new JProgressBar(0, 100);
        puanBar.setBounds(140, soruY + 8, 300, 20);
        puanBar.setStringPainted(true);
        puanBar.setString("0 / 100");
        puanBar.setForeground(new Color(39, 174, 96));
        puanBar.setBackground(arkaplan);
        anketPanel.add(puanBar);

        puanLabel = new JLabel("Henüz puan verilmedi");
        puanLabel.setFont(new Font("SansSerif", Font.ITALIC, 10));
        puanLabel.setForeground(new Color(127, 140, 141));
        puanLabel.setBounds(450, soruY + 8, 110, 18);
        anketPanel.add(puanLabel);

        // Yorum alanı
        JLabel yorumLabel = new JLabel("Yorumunuz:");
        yorumLabel.setFont(new Font("SansSerif", Font.PLAIN, 11));
        yorumLabel.setForeground(yaziRenk);
        yorumLabel.setBounds(15, soruY + 35, 100, 18);
        anketPanel.add(yorumLabel);

        JTextArea yorumArea = new JTextArea();
        yorumArea.setFont(new Font("SansSerif", Font.PLAIN, 11));
        yorumArea.setBackground(arkaplan);
        yorumArea.setForeground(yaziRenk);
        yorumArea.setCaretColor(yaziRenk);
        yorumArea.setLineWrap(true);
        yorumArea.setWrapStyleWord(true);
        
        JScrollPane yorumScroll = new JScrollPane(yorumArea);
        yorumScroll.setBounds(15, soruY + 55, 540, 45);
        yorumScroll.setBorder(BorderFactory.createLineBorder(borderRenk));
        anketPanel.add(yorumScroll);

        // Gönder butonu
        JButton gonderBtn = new JButton("Anketi Gönder");
        gonderBtn.setBounds(220, soruY + 108, 130, 26);
        gonderBtn.setFont(new Font("SansSerif", Font.BOLD, 11));
        gonderBtn.setBackground(basariRenk);
        gonderBtn.setForeground(Color.WHITE);
        gonderBtn.setFocusPainted(false);
        gonderBtn.setBorder(BorderFactory.createEmptyBorder());
        gonderBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        gonderBtn.addActionListener(e -> {
            anketKaydet(yorumArea.getText());
            UyariDialog.bilgi(this, "Değerlendirmeniz kaydedildi!\nTeşekkür ederiz.", "Anket Gönderildi");
            anketToggle.setSelected(false);
            anketToggle.setText("Anketi Göster");
            anketPanel.setVisible(false);
        });
        anketPanel.add(gonderBtn);

        contentPanel.add(anketPanel);

        // Alt butonlar
        JButton yeniBtn = createButton("Yeni Bilet Al", 325, 600, true, anaRenk, panelRenk, yaziRenk, borderRenk); // Ortalandı
        yeniBtn.setSize(130, 36);
        yeniBtn.addActionListener(e -> {
            kayanTimer.stop();
            NavigasyonPanel.sifirla();
            new Giris_Sayfasi().setVisible(true);
            dispose();
        });
        contentPanel.add(yeniBtn);

        JButton kapatBtn = createButton("Kapat", 475, 600, false, anaRenk, panelRenk, yaziRenk, borderRenk); // Ortalandı
        kapatBtn.addActionListener(e -> {
            kayanTimer.stop();
            System.exit(0);
        });
        contentPanel.add(kapatBtn);

        mainPanel.add(contentPanel, BorderLayout.CENTER);
        mainPanel.add(new NavigasyonPanel(this, 5), BorderLayout.SOUTH);
        setContentPane(mainPanel);

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                kayanTimer.stop();
            }
        });

        getRootPane().registerKeyboardAction(e -> {
            kayanTimer.stop();
            System.exit(0);
        }, KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0), JComponent.WHEN_IN_FOCUSED_WINDOW);
    }

    private void puanGuncelle() {
        int toplamPuan = 0;
        int cevaplanmis = 0;
        
        for (ButtonGroup group : soruGruplari.values()) {
            ButtonModel selected = group.getSelection();
            if (selected != null) {
                toplamPuan += Integer.parseInt(selected.getActionCommand());
                cevaplanmis++;
            }
        }
        
        if (cevaplanmis > 0) {
            int ortalama = toplamPuan / cevaplanmis;
            puanBar.setValue(ortalama);
            puanBar.setString(ortalama + " / 100");
            
            // Renk değişimi
            if (ortalama >= 75) {
                puanBar.setForeground(new Color(39, 174, 96)); // Yeşil
                puanLabel.setText("Mükemmel!");
            } else if (ortalama >= 50) {
                puanBar.setForeground(new Color(241, 196, 15)); // Sarı
                puanLabel.setText("İyi");
            } else {
                puanBar.setForeground(new Color(231, 76, 60)); // Kırmızı
                puanLabel.setText("Geliştirilmeli");
            }
        }
    }

    private void anketKaydet(String yorum) {
        try {
            File dosya = new File("src/data/anket_sonuclari.txt");
            dosya.getParentFile().mkdirs();
            
            FileWriter fw = new FileWriter(dosya, true); // append mode
            BufferedWriter bw = new BufferedWriter(fw);
            
            String tarih = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm"));
            
            bw.write("=== ANKET SONUCU ===\n");
            bw.write("Bilet No: " + (biletNo.isEmpty() ? "Bilinmiyor" : biletNo) + "\n");
            bw.write("Tarih: " + tarih + "\n");
            bw.write("---\n");
            
            int toplamPuan = 0;
            int cevaplanmis = 0;
            
            for (Map.Entry<String, ButtonGroup> entry : soruGruplari.entrySet()) {
                String soru = entry.getKey();
                ButtonGroup group = entry.getValue();
                ButtonModel selected = group.getSelection();
                
                String cevap = "Cevaplanmadı";
                int puan = 0;
                
                if (selected != null) {
                    puan = Integer.parseInt(selected.getActionCommand());
                    toplamPuan += puan;
                    cevaplanmis++;
                    
                    cevap = switch (puan) {
                        case 100 -> "Çok İyi";
                        case 75 -> "İyi";
                        case 50 -> "Orta";
                        case 25 -> "Kötü";
                        default -> "?";
                    };
                }
                
                bw.write(soru + ": " + cevap + " (" + puan + " puan)\n");
            }
            
            int ortalama = cevaplanmis > 0 ? toplamPuan / cevaplanmis : 0;
            bw.write("---\n");
            bw.write("Ortalama Puan: " + ortalama + " / 100\n");
            
            if (!yorum.trim().isEmpty()) {
                bw.write("Yorum: " + yorum.trim() + "\n");
            }
            
            bw.write("\n");
            bw.close();
            
        } catch (Exception e) {
            System.err.println("Anket kayıt hatası: " + e.getMessage());
        }
    }

    private void addBilgiSatiri(JPanel panel, String label, String value, int y, Color fg) {
        JLabel lbl = new JLabel(label);
        lbl.setFont(new Font("SansSerif", Font.BOLD, 11));
        lbl.setForeground(fg);
        lbl.setBounds(15, y, 85, 20);
        panel.add(lbl);

        JLabel val = new JLabel(value);
        val.setFont(new Font("SansSerif", Font.PLAIN, 11));
        val.setForeground(fg);
        val.setBounds(105, y, 420, 20);
        panel.add(val);
    }

    private JButton createButton(String t, int x, int y, boolean primary, Color ana, Color panel, Color yazi, Color border) {
        JButton b = new JButton(t);
        b.setBounds(x, y, 100, 34);
        b.setFont(new Font("SansSerif", primary ? Font.BOLD : Font.PLAIN, 12));
        b.setBackground(primary ? ana : panel);
        b.setForeground(primary ? Color.WHITE : yazi);
        b.setBorder(primary ? BorderFactory.createEmptyBorder() : BorderFactory.createLineBorder(border));
        b.setFocusPainted(false);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return b;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Bilet_Bilgilerini_Goruntuleme().setVisible(true));
    }
}
