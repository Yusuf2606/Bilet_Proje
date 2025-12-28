package frame;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.List;
import java.util.Random;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import javax.swing.*;

/**
 * Giriş Sayfası
 */
public class Giris_Sayfasi extends javax.swing.JFrame {
  
    private ArrayList<String> cumleler = new ArrayList<>();
    private ArrayList<ImageIcon> hazirGorseller = new ArrayList<>();
    private int cumleIndex = 0;
    private int gorselIndex = 0;
    
    // UI Components
    private JLabel mesajLabel;
    private JLabel gorselLabel;
    private JPanel solPanel;
    private JPanel sagPanel;
    
    public Giris_Sayfasi() {
        initComponents();
        tavsiyeYazilari();
        
        // Görselleri arka planda yükle (UI donmasını engeller)
        new GorselYukleyici().execute();
        
        getRootPane().registerKeyboardAction(
            e -> {
                new Bilet_Alim_Sayfasi().setVisible(true);
                dispose();
            },
            KeyStroke.getKeyStroke(KeyEvent.VK_ENTER, 0),
            JComponent.WHEN_IN_FOCUSED_WINDOW
        );
    }
    
    // SwingWorker ile arka planda görsel yükleme
    private class GorselYukleyici extends SwingWorker<Void, Void> {
        @Override
        protected Void doInBackground() throws Exception {
            File gorselKlasoru = new File("gorseller");
            if (gorselKlasoru.exists() && gorselKlasoru.isDirectory()) {
                File[] dosyalar = gorselKlasoru.listFiles((dir, name) -> 
                    name.toLowerCase().endsWith(".jpg") || 
                    name.toLowerCase().endsWith(".jpeg") || 
                    name.toLowerCase().endsWith(".png"));
                
                if (dosyalar != null) {
                    int targetWidth = 475; // Sol panel genişliği
                    int targetHeight = 700; // Pencere yüksekliği
                    
                    for (File dosya : dosyalar) {
                        try {
                            BufferedImage img = ImageIO.read(dosya);
                            if (img != null) {
                                // Aspect ratio koruyarak ölçekle
                                double widthRatio = (double) targetWidth / img.getWidth();
                                double heightRatio = (double) targetHeight / img.getHeight();
                                // "Cover" efekti için max ratio kullanabiliriz veya "Contain" için min.
                                // Kullanıcı "güzel gözüksün" dedi, genelde cover veya contain tercih edilir.
                                // Contain (resim sığsın) daha güvenli:
                                double ratio = Math.min(widthRatio, heightRatio);
                                
                                int newWidth = (int) (img.getWidth() * ratio);
                                int newHeight = (int) (img.getHeight() * ratio);
                                
                                // Çok küçük resimleri büyütmek istemezsek:
                                // if (ratio > 1) ratio = 1;
                                
                                Image scaledImg = img.getScaledInstance(newWidth, newHeight, Image.SCALE_SMOOTH);
                                hazirGorseller.add(new ImageIcon(scaledImg));
                            }
                        } catch (IOException ignored) {}
                    }
                }
            }
            return null;
        }

        @Override
        protected void done() {
            if (!hazirGorseller.isEmpty()) {
                gorselLabel.setText(""); // "Yükleniyor..." yazısını kaldır
                gorselLabel.setIcon(hazirGorseller.get(0));
                
                // Tıklama özelliği ekle
                MouseAdapter listener = new MouseAdapter() {
                    @Override
                    public void mouseClicked(MouseEvent e) {
                        sonrakiGorsel();
                    }
                };
                gorselLabel.addMouseListener(listener);
                solPanel.addMouseListener(listener); // Boşluğa tıklayınca da değişsin
                solPanel.setCursor(new Cursor(Cursor.HAND_CURSOR));
            } else {
                gorselLabel.setText("Görsel Bulunamadı");
            }
        }
    }

    private void sonrakiGorsel() {
        if (hazirGorseller.isEmpty()) return;
        gorselIndex = (gorselIndex + 1) % hazirGorseller.size();
        gorselLabel.setIcon(hazirGorseller.get(gorselIndex));
    }
    
    private void tavsiyeYazilari() {
        try {
            InputStream is = getClass().getResourceAsStream("/data/mesajlar.txt");
            if (is == null) {
                File f = new File("src/data/mesajlar.txt");
                if (f.exists()) is = new FileInputStream(f);
            }
            if (is != null) {
                try (Scanner scanner = new Scanner(is, "UTF-8")) {
                    while (scanner.hasNextLine()) {
                        String cumle = scanner.nextLine().trim();
                        if (!cumle.isEmpty()) cumleler.add(cumle);
                    }
                }
            }
        } catch (Exception ex) {}
        
        if (cumleler.isEmpty()) {
            cumleler.add("Yağmurlu günlerde şemsiyenizi yanınıza almayı unutmayın.");
            cumleler.add("Değerli eşyalarınızı yanınızda taşıyın.");
            cumleler.add("İyi yolculuklar dileriz!");
        }
    }
    
    private void degistirme() {
        if (!cumleler.isEmpty()) {
            mesajLabel.setText("<html><center>" + cumleler.get(cumleIndex % cumleler.size()) + "</center></html>");
            cumleIndex++;
        }
    }

    private void initComponents() {
        Color anaRenk = TemaYonetici.getAnaRenk();
        Color arkaplan = TemaYonetici.getArkaplanRenk();
        Color yaziRenk = TemaYonetici.getYaziRenk();
        Color panelRenk = TemaYonetici.getPanelRenk();
        Color borderRenk = TemaYonetici.getBorderRenk();

        setTitle("Bilet Satış Sistemi");
        setSize(950, 750);
        setResizable(false);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Ana Panel: 1 Satır, 2 Sütun
        JPanel mainPanel = new JPanel(new GridLayout(1, 2));
        setContentPane(mainPanel);

        // --- SOL PANEL (Görsel) ---
        solPanel = new JPanel(new GridBagLayout());
        solPanel.setBackground(new Color(30, 30, 30)); // Görsel için koyu arkaplan
        
        gorselLabel = new JLabel("Görseller Yükleniyor...", SwingConstants.CENTER);
        gorselLabel.setForeground(Color.GRAY);
        solPanel.add(gorselLabel);
        
        mainPanel.add(solPanel);

        // --- SAĞ PANEL (Kontroller) ---
        sagPanel = new JPanel(null); // Özgür yerleşim için null layout
        sagPanel.setBackground(arkaplan);
        
        // Üst Kısım (Header + Dark Mode)
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBounds(0, 0, 475, 80);
        headerPanel.setBackground(anaRenk);
        
        JLabel baslik = new JLabel("Bilet Satış Sistemi", SwingConstants.CENTER);
        baslik.setFont(new Font("SansSerif", Font.BOLD, 24));
        baslik.setForeground(Color.WHITE);
        headerPanel.add(baslik, BorderLayout.CENTER);
        
        JPanel dmBtnContainer = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        dmBtnContainer.setOpaque(false);
        dmBtnContainer.add(TemaYonetici.createDarkModeButton(this));
        headerPanel.add(dmBtnContainer, BorderLayout.EAST);
        
        sagPanel.add(headerPanel);

        // Hoş Geldiniz
        JLabel hosgeldin = new JLabel("Hoş Geldiniz", SwingConstants.CENTER);
        hosgeldin.setFont(new Font("SansSerif", Font.PLAIN, 28));
        hosgeldin.setForeground(yaziRenk);
        hosgeldin.setBounds(0, 150, 475, 40);
        sagPanel.add(hosgeldin);

        // Mesaj Kutusu
        JPanel mesajBox = new JPanel(new BorderLayout());
        mesajBox.setBounds(40, 250, 395, 120);
        mesajBox.setBackground(panelRenk);
        mesajBox.setBorder(BorderFactory.createLineBorder(borderRenk));
        
        mesajLabel = new JLabel("<html><center>Günün tavsiyesini görmek için<br>butona tıklayın.</center></html>", SwingConstants.CENTER);
        mesajLabel.setFont(new Font("SansSerif", Font.ITALIC, 16));
        mesajLabel.setForeground(yaziRenk);
        mesajBox.add(mesajLabel, BorderLayout.CENTER);
        sagPanel.add(mesajBox);

        // Buton: Tavsiye Al
        JButton tavsiyeBtn = new JButton("Tavsiye Al");
        tavsiyeBtn.setBounds(140, 400, 195, 45); // Ortalanmış
        tavsiyeBtn.setFont(new Font("SansSerif", Font.PLAIN, 15));
        tavsiyeBtn.setBackground(panelRenk);
        tavsiyeBtn.setForeground(yaziRenk);
        tavsiyeBtn.setBorder(BorderFactory.createLineBorder(borderRenk));
        tavsiyeBtn.setFocusPainted(false);
        tavsiyeBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        tavsiyeBtn.addActionListener(e -> degistirme());
        sagPanel.add(tavsiyeBtn);

        // Buton: Devam Et
        JButton devamBtn = new JButton("DEVAM ET");
        devamBtn.setBounds(85, 550, 305, 60); // Daha büyük, en altta
        devamBtn.setFont(new Font("SansSerif", Font.BOLD, 20));
        devamBtn.setBackground(anaRenk);
        devamBtn.setForeground(Color.WHITE);
        devamBtn.setBorder(BorderFactory.createEmptyBorder());
        devamBtn.setFocusPainted(false);
        devamBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        devamBtn.addActionListener(e -> {
            NavigasyonPanel.sifirla();
            new Bilet_Alim_Sayfasi().setVisible(true);
            dispose();
        });
        sagPanel.add(devamBtn);

        mainPanel.add(sagPanel);
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new Giris_Sayfasi().setVisible(true));
    }
}
