package frame;

import biletIslemleri.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

/**
 * Ödeme Ekranı - Geliştirilmiş mantık
 */
public class Odeme_Ekrani extends JFrame {

    private String odemeYontemi;
    private JPasswordField kartNoField, cvvField;
    private JComboBox<String> ayCombo, yilCombo;
    private JTextField adField;
    private String biletNo; // Oluşturulan bilet numarası

    public Odeme_Ekrani() {
        this("KART");
    }

    public Odeme_Ekrani(String yontem) {
        this.odemeYontemi = yontem;
        this.biletNo = biletNoOlustur(); // Bilet numarasını önceden oluştur
        
        Color anaRenk = TemaYonetici.getAnaRenk();
        Color arkaplan = TemaYonetici.getArkaplanRenk();
        Color yaziRenk = TemaYonetici.getYaziRenk();
        Color panelRenk = TemaYonetici.getPanelRenk();
        Color borderRenk = TemaYonetici.getBorderRenk();

        setTitle("Ödeme");
        setSize(950, 750);
        setResizable(false);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(arkaplan);

        // Üst başlık
        JPanel ustPanel = new JPanel(new BorderLayout());
        ustPanel.setBackground(anaRenk);
        ustPanel.setPreferredSize(new Dimension(950, 50));
        String baslikText = switch (yontem) {
            case "HAVALE" -> "Havale/EFT ile Ödeme";
            case "NAKIT" -> "Nakit Ödeme";
            default -> "Kart ile Ödeme";
        };
        JLabel baslik = new JLabel(baslikText, SwingConstants.CENTER);
        baslik.setFont(new Font("SansSerif", Font.BOLD, 17));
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

        // Yolcu ve bilet bilgisi
        Yolcu yolcu = Bilet_Alim_Sayfasi.getAktifYolcu();
        if (yolcu != null) {
            JLabel yolcuLabel = new JLabel("Yolcu: " + yolcu.getIsim() + " " + yolcu.getSoyisim());
            yolcuLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
            yolcuLabel.setForeground(yaziRenk);
            yolcuLabel.setBounds(30, 8, 300, 18);
            contentPanel.add(yolcuLabel);
            
            // Bilet numarasını göster
            JLabel biletNoLabel = new JLabel("Bilet No: " + biletNo);
            biletNoLabel.setFont(new Font("SansSerif", Font.BOLD, 12));
            biletNoLabel.setForeground(new Color(39, 174, 96));
            biletNoLabel.setBounds(300, 8, 200, 18);
            contentPanel.add(biletNoLabel);
        }

        if ("KART".equals(yontem)) {
            createKartPanel(contentPanel, panelRenk, yaziRenk, borderRenk);
        } else if ("HAVALE".equals(yontem)) {
            createHavalePanel(contentPanel, panelRenk, yaziRenk, borderRenk);
        } else {
            createNakitPanel(contentPanel, panelRenk, yaziRenk, borderRenk);
        }

        // Butonlar - Ortalandı
        JButton geriBtn = createButton("Geri", 350, 400, false, anaRenk, panelRenk, yaziRenk, borderRenk);
        geriBtn.addActionListener(e -> { new Odeme_Yontemi_Secimi().setVisible(true); dispose(); });
        contentPanel.add(geriBtn);

        JButton onayla = createButton("Ödemeyi Tamamla", 470, 400, true, anaRenk, panelRenk, yaziRenk, borderRenk);
        onayla.setSize(160, 32);
        onayla.addActionListener(e -> odemeYap());
        contentPanel.add(onayla);

        mainPanel.add(contentPanel, BorderLayout.CENTER);
        mainPanel.add(new NavigasyonPanel(this, 4), BorderLayout.SOUTH);
        setContentPane(mainPanel);

        getRootPane().registerKeyboardAction(e -> odemeYap(),
            KeyStroke.getKeyStroke(KeyEvent.VK_ENTER, 0), JComponent.WHEN_IN_FOCUSED_WINDOW);
    }

    private String biletNoOlustur() {
        Random r = new Random();
        return "BLT" + (100000 + r.nextInt(900000));
    }

    private void createKartPanel(JPanel parent, Color panel, Color yazi, Color border) {
        JPanel p = createFormPanel("Kart Bilgileri", 235, 80, 480, 200, panel, yazi, border); // Konum ortalandı
        
        addLabel(p, "Kart Üzerindeki Ad:", 20, 30, yazi);
        adField = new JTextField();
        adField.setBounds(170, 30, 250, 26);
        adField.setBackground(panel);
        adField.setForeground(yazi);
        adField.setCaretColor(yazi);
        p.add(adField);

        addLabel(p, "Kart Numarası:", 20, 65, yazi);
        kartNoField = new JPasswordField();
        kartNoField.setBounds(170, 65, 190, 26);
        kartNoField.setBackground(panel);
        kartNoField.setForeground(yazi);
        kartNoField.setCaretColor(yazi);
        p.add(kartNoField);
        
        JCheckBox gosterKart = new JCheckBox("Göster");
        gosterKart.setBounds(365, 65, 70, 26);
        gosterKart.setFont(new Font("SansSerif", Font.PLAIN, 11));
        gosterKart.setBackground(panel);
        gosterKart.setForeground(yazi);
        gosterKart.setFocusPainted(false);
        gosterKart.addActionListener(e -> kartNoField.setEchoChar(gosterKart.isSelected() ? (char)0 : '*'));
        p.add(gosterKart);

        addLabel(p, "Son Kullanma:", 20, 100, yazi);
        
        // Ay ve Yıl Dropdownları
        String[] aylar = new String[12];
        for(int i=1; i<=12; i++) aylar[i-1] = String.format("%02d", i);
        ayCombo = new JComboBox<>(aylar);
        ayCombo.setBounds(170, 100, 50, 26);
        p.add(ayCombo);

        String[] yillar = new String[10];
        for(int i=0; i<10; i++) yillar[i] = String.valueOf(2026 + i);
        yilCombo = new JComboBox<>(yillar);
        yilCombo.setBounds(230, 100, 70, 26);
        p.add(yilCombo);

        addLabel(p, "CVV:", 20, 135, yazi);
        cvvField = new JPasswordField();
        cvvField.setBounds(170, 135, 60, 26);
        cvvField.setBackground(panel);
        cvvField.setForeground(yazi);
        cvvField.setCaretColor(yazi);
        p.add(cvvField);
        
        JCheckBox gosterCvv = new JCheckBox("Göster");
        gosterCvv.setBounds(235, 135, 70, 26);
        gosterCvv.setFont(new Font("SansSerif", Font.PLAIN, 11));
        gosterCvv.setBackground(panel);
        gosterCvv.setForeground(yazi);
        gosterCvv.setFocusPainted(false);
        gosterCvv.addActionListener(e -> cvvField.setEchoChar(gosterCvv.isSelected() ? (char)0 : '*'));
        p.add(gosterCvv);

        parent.add(p);
    }

    private void createHavalePanel(JPanel parent, Color panel, Color yazi, Color border) {
        JPanel p = createFormPanel("Havale Bilgileri", 235, 35, 480, 220, panel, yazi, border); // Ortalandı
        
        // Bilet numarasını burada belirgin göster
        JLabel biletUyari = new JLabel("Bilet Numaranız: " + biletNo);
        biletUyari.setFont(new Font("SansSerif", Font.BOLD, 14));
        biletUyari.setForeground(new Color(39, 174, 96));
        biletUyari.setBounds(20, 30, 400, 25);
        p.add(biletUyari);

        JLabel ibanLabel = new JLabel("<html><b>IBAN:</b> TR12 3456 7890 1234 5678 9012 34</html>");
        ibanLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));
        ibanLabel.setForeground(yazi);
        ibanLabel.setBounds(20, 65, 400, 22);
        p.add(ibanLabel);

        JLabel hesapLabel = new JLabel("<html><b>Hesap Sahibi:</b> Bilet Satış A.Ş.</html>");
        hesapLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));
        hesapLabel.setForeground(yazi);
        hesapLabel.setBounds(20, 95, 400, 22);
        p.add(hesapLabel);

        JLabel aciklamaLabel = new JLabel("<html><b>Açıklama:</b> " + biletNo + " yazarak transfer yapın.</html>");
        aciklamaLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));
        aciklamaLabel.setForeground(yazi);
        aciklamaLabel.setBounds(20, 125, 430, 22);
        p.add(aciklamaLabel);

        JLabel notLabel = new JLabel("Transfer sonrası biletiniz otomatik onaylanacaktır.");
        notLabel.setFont(new Font("SansSerif", Font.ITALIC, 11));
        notLabel.setForeground(new Color(127, 140, 141));
        notLabel.setBounds(20, 165, 400, 22);
        p.add(notLabel);

        parent.add(p);
    }

    private void createNakitPanel(JPanel parent, Color panel, Color yazi, Color border) {
        JPanel p = createFormPanel("Nakit Ödeme", 235, 35, 480, 180, panel, yazi, border); // Ortalandı
        
        JLabel biletLabel = new JLabel("Bilet Numaranız: " + biletNo);
        biletLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        biletLabel.setForeground(new Color(39, 174, 96));
        biletLabel.setBounds(20, 35, 400, 25);
        p.add(biletLabel);
        
        JLabel bilgiLabel = new JLabel("<html><center>Bu numarayı terminalde gösterip nakit ödeme yapabilirsiniz.<br><br>Ödeme sonrası biletiniz aktif olacaktır.</center></html>");
        bilgiLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));
        bilgiLabel.setForeground(yazi);
        bilgiLabel.setBounds(20, 70, 440, 70);
        bilgiLabel.setHorizontalAlignment(SwingConstants.CENTER);
        p.add(bilgiLabel);

        parent.add(p);
    }

    private void odemeYap() {
        if ("KART".equals(odemeYontemi)) {
            // Kart validasyonu
            if (adField.getText().trim().isEmpty()) {
                UyariDialog.uyari(this, "Kart üzerindeki adı giriniz.", "Eksik Bilgi");
                return;
            }
            if (new String(kartNoField.getPassword()).length() < 16) {
                UyariDialog.uyari(this, "Geçerli bir kart numarası giriniz.", "Eksik Bilgi");
                return;
            }
            if (new String(cvvField.getPassword()).length() < 3) {
                UyariDialog.uyari(this, "CVV giriniz.", "Eksik Bilgi");
                return;
            }
            
            if (!GuvenlikSorusu.guvenlikKontrol(this)) {
                return;
            }
        }
        
        // Seçilen seferin boş koltuk sayısını güncelle (arttırılan doluluk)
        Yolcu yolcu = Bilet_Alim_Sayfasi.getAktifYolcu();
        if (yolcu != null && yolcu.getSecilenSefer() != null) {
            yolcu.getSecilenSefer().koltukDoldur();
            // Değişikliği dosyaya kaydet
            FiyatOkuyucu.dosyayaYaz();
        }

        NavigasyonPanel.odemeTamamlandi();
        UyariDialog.bilgi(this, "Ödeme başarılı!\nBilet No: " + biletNo, "Başarılı");
        new Bilet_Bilgilerini_Goruntuleme(odemeYontemi, biletNo).setVisible(true);
        dispose();
    }

    private JPanel createFormPanel(String title, int x, int y, int w, int h, Color bg, Color fg, Color border) {
        JPanel p = new JPanel(null);
        p.setBounds(x, y, w, h);
        p.setBackground(bg);
        p.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(border), title, javax.swing.border.TitledBorder.LEFT, javax.swing.border.TitledBorder.TOP, new Font("SansSerif", Font.BOLD, 12), fg));
        return p;
    }

    private void addLabel(JPanel p, String t, int x, int y, Color fg) {
        JLabel l = new JLabel(t);
        l.setFont(new Font("SansSerif", Font.PLAIN, 12));
        l.setForeground(fg);
        l.setBounds(x, y, 140, 22);
        p.add(l);
    }

    private JButton createButton(String t, int x, int y, boolean primary, Color ana, Color panel, Color yazi, Color border) {
        JButton b = new JButton(t);
        b.setBounds(x, y, 100, 32);
        b.setFont(new Font("SansSerif", primary ? Font.BOLD : Font.PLAIN, 12));
        b.setBackground(primary ? ana : panel);
        b.setForeground(primary ? Color.WHITE : yazi);
        b.setBorder(primary ? BorderFactory.createEmptyBorder() : BorderFactory.createLineBorder(border));
        b.setFocusPainted(false);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return b;
    }

    public static void main(String[] args) { SwingUtilities.invokeLater(() -> new Odeme_Ekrani("KART").setVisible(true)); }
}
