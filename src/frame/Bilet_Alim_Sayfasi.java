package frame;

import biletIslemleri.*;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;

/**
 * Bilet Alım Sayfası
 */
public class Bilet_Alim_Sayfasi extends JFrame {

    private static Yolcu aktifYolcu = new Yolcu();
    
    private static String kaydedilenIsim = "";
    private static String kaydedilenSoyisim = "";
    private static int kaydedilenBiletTuruIndex = 5;
    private static int kaydedilenNeredenIndex = 5;
    private static int kaydedilenNereyeIndex = 33;
    private static int kaydedilenTarihIndex = 0;
    private static int kaydedilenSaatIndex = 0;
    
    private JTextField tfIsim, tfSoyisim;
    private JComboBox<String> biletTuruCombo, neredenCombo, nereyeCombo, tarihCombo, saatCombo;

    public Bilet_Alim_Sayfasi() {
        Color anaRenk = TemaYonetici.getAnaRenk();
        Color arkaplan = TemaYonetici.getArkaplanRenk();
        Color yaziRenk = TemaYonetici.getYaziRenk();
        Color panelRenk = TemaYonetici.getPanelRenk();
        Color borderRenk = TemaYonetici.getBorderRenk();
        
        setTitle("Bilet Alım");
        setSize(950, 750);
        setResizable(false);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(arkaplan);

        // Üst başlık
        JPanel ustPanel = new JPanel(new BorderLayout());
        ustPanel.setBackground(anaRenk);
        ustPanel.setPreferredSize(new Dimension(950, 55));
        JLabel baslik = new JLabel("Bilet Bilgileri", SwingConstants.CENTER);
        baslik.setFont(new Font("SansSerif", Font.BOLD, 20));
        baslik.setForeground(Color.WHITE);
        ustPanel.add(baslik, BorderLayout.CENTER);
        
        JPanel darkPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 5, 5));
        darkPanel.setOpaque(false);
        darkPanel.add(TemaYonetici.createDarkModeButton(this));
        ustPanel.add(darkPanel, BorderLayout.EAST);
        
        mainPanel.add(ustPanel, BorderLayout.NORTH);

        // Form paneli
        JPanel formPanel = new JPanel(null);
        formPanel.setBackground(arkaplan);

        // Yolcu Bilgileri
        JPanel yolcuPanel = createSectionPanel("Yolcu Bilgileri", 85, 45, 350, 200, panelRenk, yaziRenk, borderRenk); // Konumlar güncellendi
        addLabel(yolcuPanel, "Ad:", 20, 30, yaziRenk);
        tfIsim = createTextField(kaydedilenIsim, panelRenk, yaziRenk, borderRenk);
        tfIsim.setBounds(90, 30, 200, 28);
        yolcuPanel.add(tfIsim);
        
        addLabel(yolcuPanel, "Soyad:", 20, 75, yaziRenk); // Aralık arttırıldı
        tfSoyisim = createTextField(kaydedilenSoyisim, panelRenk, yaziRenk, borderRenk);
        tfSoyisim.setBounds(90, 75, 200, 28);
        yolcuPanel.add(tfSoyisim);
        
        addLabel(yolcuPanel, "Bilet Türü:", 20, 120, yaziRenk); // Aralık arttırıldı
        biletTuruCombo = new JComboBox<>(new String[]{"Şehit Yakını", "Gazi Yakını", "Öğrenci", "Öğretmen", "65+", "Tam"});
        biletTuruCombo.setSelectedIndex(kaydedilenBiletTuruIndex);
        biletTuruCombo.setBounds(90, 120, 200, 26);
        biletTuruCombo.addActionListener(e -> formBilgileriniKaydet());
        yolcuPanel.add(biletTuruCombo);
        formPanel.add(yolcuPanel);

        // Seyahat Bilgileri
        String[] iller = {"Adana","Adıyaman","Afyonkarahisar","Ağrı","Amasya","Ankara","Antalya","Artvin","Aydın","Balıkesir",
            "Bilecik","Bingöl","Bitlis","Bolu","Burdur","Bursa","Çanakkale","Çankırı","Çorum","Denizli",
            "Diyarbakır","Edirne","Elazığ","Erzincan","Erzurum","Eskişehir","Gaziantep","Giresun","Gümüşhane","Hakkari",
            "Hatay","Isparta","Mersin","İstanbul","İzmir","Kars","Kastamonu","Kayseri","Kırklareli","Kırşehir",
            "Kocaeli","Konya","Kütahya","Malatya","Manisa","Kahramanmaraş","Mardin","Muğla","Muş","Nevşehir",
            "Niğde","Ordu","Rize","Sakarya","Samsun","Siirt","Sinop","Sivas","Tekirdağ","Tokat",
            "Trabzon","Tunceli","Şanlıurfa","Uşak","Van","Yozgat","Zonguldak","Aksaray","Bayburt","Karaman",
            "Kırıkkale","Batman","Şırnak","Bartın","Ardahan","Iğdır","Yalova","Karabük","Kilis","Osmaniye","Düzce"};

        JPanel seyahatPanel = createSectionPanel("Seyahat Bilgileri", 515, 45, 350, 200, panelRenk, yaziRenk, borderRenk); // Konumlar güncellendi
        addLabel(seyahatPanel, "Nereden:", 20, 30, yaziRenk);
        neredenCombo = new JComboBox<>(iller);
        neredenCombo.setSelectedIndex(kaydedilenNeredenIndex);
        neredenCombo.setBounds(90, 30, 200, 26);
        neredenCombo.addActionListener(e -> { formBilgileriniKaydet(); ayniIlKontrol(); });
        seyahatPanel.add(neredenCombo);
        
        addLabel(seyahatPanel, "Nereye:", 20, 75, yaziRenk); // Aralık arttırıldı
        nereyeCombo = new JComboBox<>(iller);
        nereyeCombo.setSelectedIndex(kaydedilenNereyeIndex);
        nereyeCombo.setBounds(90, 75, 200, 26);
        nereyeCombo.addActionListener(e -> { formBilgileriniKaydet(); ayniIlKontrol(); });
        seyahatPanel.add(nereyeCombo);
        
        addLabel(seyahatPanel, "Tarih:", 20, 120, yaziRenk); // Aralık arttırıldı
        
        // Ocak 2026 günleri (1-31)
        String[] tarihler = new String[31];
        for (int i = 1; i <= 31; i++) {
            tarihler[i-1] = String.format("%02d.01.2026", i);
        }
        
        tarihCombo = new JComboBox<>(tarihler);
        // Eğer kaydedilen index yeni array sınırları dışındaysa 0 yap
        if (kaydedilenTarihIndex >= tarihler.length) kaydedilenTarihIndex = 0;
        
        tarihCombo.setSelectedIndex(kaydedilenTarihIndex);
        tarihCombo.setBounds(90, 120, 100, 26);
        tarihCombo.addActionListener(e -> formBilgileriniKaydet());
        seyahatPanel.add(tarihCombo);
        
        addLabel(seyahatPanel, "Saat:", 200, 120, yaziRenk); // Aynı hizaya
        saatCombo = new JComboBox<>(new String[]{"09:00", "12:00", "15:00", "18:00", "21:00"});
        saatCombo.setSelectedIndex(kaydedilenSaatIndex);
        saatCombo.setBounds(240, 120, 80, 26);
        saatCombo.addActionListener(e -> formBilgileriniKaydet());
        seyahatPanel.add(saatCombo);
        formPanel.add(seyahatPanel);

        // Butonlar - Ortalandı
        JButton biletlerBtn = createButton("Uygun Biletleri Gör", 375, 300, 200, 45, true, anaRenk, panelRenk, yaziRenk, borderRenk); // Daha büyük buton, ortada
        biletlerBtn.setFont(new Font("SansSerif", Font.BOLD, 14));
        biletlerBtn.addActionListener(e -> { formBilgileriniKaydet(); if (kontrol()) { yolcuBilgileriniKaydet(); new Uygun_Bilet_Goruntuleme_Sayfasi().setVisible(true); dispose(); } });
        formPanel.add(biletlerBtn);

        JButton geriBtn = createButton("Geri", 85, 300, 100, 35, false, anaRenk, panelRenk, yaziRenk, borderRenk);
        geriBtn.addActionListener(e -> { formBilgileriniKaydet(); new Giris_Sayfasi().setVisible(true); dispose(); });
        formPanel.add(geriBtn);

        // Devam aslında 'Uygun Biletleri Gör' ile aynı işlevi yapmalı veya bir sonraki adıma geçmeli
        // Mevcut akışta 'Devam' -> Ödeme sayfasına atlıyor (bilet seçmeden?).
        // Koddaki mantık: biletlerBtn -> Uygun Bilet Sayfası, ileriBtn -> Ödeme Yöntemi.
        // Bilet seçmeden ödemeye gidilmemeli. 
        // Ancak orijinal kodda vardı. Kullanıcı 'uygun biletleri görme ekranı'ndan bahsettiğine göre oraya gitmek istiyor.
        // Ben sadece görsel düzenleme yapıyorum.
        JButton ileriBtn = createButton("Hızlı Devam", 765, 300, 100, 35, false, anaRenk, panelRenk, yaziRenk, borderRenk); // Sağ tarafa
        ileriBtn.addActionListener(e -> { formBilgileriniKaydet(); if (kontrol()) { yolcuBilgileriniKaydet(); new Odeme_Yontemi_Secimi().setVisible(true); dispose(); } });
        formPanel.add(ileriBtn);


        tfIsim.addFocusListener(new FocusAdapter() { public void focusLost(FocusEvent e) { formBilgileriniKaydet(); } });
        tfSoyisim.addFocusListener(new FocusAdapter() { public void focusLost(FocusEvent e) { formBilgileriniKaydet(); } });

        mainPanel.add(formPanel, BorderLayout.CENTER);
        mainPanel.add(new NavigasyonPanel(this, 2), BorderLayout.SOUTH);
        setContentPane(mainPanel);

        getRootPane().registerKeyboardAction(e -> { formBilgileriniKaydet(); if (kontrol()) { yolcuBilgileriniKaydet(); new Odeme_Yontemi_Secimi().setVisible(true); dispose(); } },
            KeyStroke.getKeyStroke(KeyEvent.VK_ENTER, 0), JComponent.WHEN_IN_FOCUSED_WINDOW);
        getRootPane().registerKeyboardAction(e -> { formBilgileriniKaydet(); new Giris_Sayfasi().setVisible(true); dispose(); },
            KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0), JComponent.WHEN_IN_FOCUSED_WINDOW);
    }

    private JPanel createSectionPanel(String title, int x, int y, int w, int h, Color bg, Color fg, Color border) {
        JPanel p = new JPanel(null);
        p.setBounds(x, y, w, h);
        p.setBackground(bg);
        p.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(border), title, TitledBorder.LEFT, TitledBorder.TOP, new Font("SansSerif", Font.BOLD, 12), fg));
        return p;
    }

    private void addLabel(JPanel p, String t, int x, int y, Color fg) {
        JLabel l = new JLabel(t);
        l.setFont(new Font("SansSerif", Font.PLAIN, 12));
        l.setForeground(fg);
        l.setBounds(x, y, 70, 22);
        p.add(l);
    }

    private JTextField createTextField(String t, Color bg, Color fg, Color border) {
        JTextField tf = new JTextField(t);
        tf.setFont(new Font("SansSerif", Font.PLAIN, 12));
        tf.setBackground(bg);
        tf.setForeground(fg);
        tf.setCaretColor(fg);
        tf.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(border), BorderFactory.createEmptyBorder(2, 6, 2, 6)));
        return tf;
    }

    private JButton createButton(String t, int x, int y, int w, int h, boolean primary, Color ana, Color panel, Color yazi, Color border) {
        JButton b = new JButton(t);
        b.setBounds(x, y, w, h);
        b.setFont(new Font("SansSerif", primary ? Font.BOLD : Font.PLAIN, 12));
        b.setBackground(primary ? ana : panel);
        b.setForeground(primary ? Color.WHITE : yazi);
        b.setBorder(primary ? BorderFactory.createEmptyBorder() : BorderFactory.createLineBorder(border));
        b.setFocusPainted(false);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return b;
    }

    private void ayniIlKontrol() {
        if (neredenCombo.getSelectedItem() != null && neredenCombo.getSelectedItem().equals(nereyeCombo.getSelectedItem())) {
            UyariDialog.uyari(this, "Nereden ve Nereye aynı olamaz!", "Uyarı");
        }
    }

    private void formBilgileriniKaydet() {
        kaydedilenIsim = tfIsim.getText();
        kaydedilenSoyisim = tfSoyisim.getText();
        kaydedilenBiletTuruIndex = biletTuruCombo.getSelectedIndex();
        kaydedilenNeredenIndex = neredenCombo.getSelectedIndex();
        kaydedilenNereyeIndex = nereyeCombo.getSelectedIndex();
        kaydedilenTarihIndex = tarihCombo.getSelectedIndex();
        kaydedilenSaatIndex = saatCombo.getSelectedIndex();
    }

    private boolean kontrol() {
        StringBuilder h = new StringBuilder();
        if (tfIsim.getText().trim().isEmpty()) h.append("• Ad boş olamaz\n");
        if (tfSoyisim.getText().trim().isEmpty()) h.append("• Soyad boş olamaz\n");
        if (neredenCombo.getSelectedItem() != null && neredenCombo.getSelectedItem().equals(nereyeCombo.getSelectedItem())) h.append("• Aynı il seçilemez\n");
        if (h.length() > 0) { UyariDialog.hata(this, h.toString(), "Eksik Bilgi"); return false; }
        return true;
    }

    private void yolcuBilgileriniKaydet() {
        aktifYolcu.setIsim(tfIsim.getText().trim());
        aktifYolcu.setSoyisim(tfSoyisim.getText().trim());
        aktifYolcu.setNereden((String) neredenCombo.getSelectedItem());
        aktifYolcu.setNereye((String) nereyeCombo.getSelectedItem());
        aktifYolcu.setTarih((String) tarihCombo.getSelectedItem());
        aktifYolcu.setSaat((String) saatCombo.getSelectedItem());

        String s = (String) biletTuruCombo.getSelectedItem();
        Bilet b = switch (s) {
            case "Şehit Yakını" -> new SehitYakiniBilet();
            case "Gazi Yakını" -> new GaziYakiniBilet();
            case "Öğrenci" -> new ÖğrenciBilet();
            case "Öğretmen" -> new ÖğretmenBilet();
            case "65+" -> new EmekliBilet();
            default -> new TamBilet();
        };
        aktifYolcu.biletAta(b);
        NavigasyonPanel.biletAlimTamamlandi();
    }

    public static Yolcu getAktifYolcu() { return aktifYolcu; }
    public static void main(String[] args) { SwingUtilities.invokeLater(() -> new Bilet_Alim_Sayfasi().setVisible(true)); }
}
