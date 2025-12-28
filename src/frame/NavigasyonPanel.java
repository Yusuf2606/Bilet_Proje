package frame;

import biletIslemleri.Yolcu;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * Navigasyon paneli - Sayfa geçiş kontrolü ile
 */
public class NavigasyonPanel extends JPanel {

    // Navigasyon durumu - hangi sayfalara erişilebilir
    private static boolean biletAlimTamamlandi = false;
    private static boolean biletSecildi = false;
    private static boolean odemeTamamlandi = false;

    public NavigasyonPanel(JFrame parent, int aktifSayfa) {
        Color arkaplan = TemaYonetici.getArkaplanRenk();
        
        setLayout(new FlowLayout(FlowLayout.CENTER, 0, 0)); 
        setBackground(arkaplan);
        setPreferredSize(new Dimension(parent.getWidth(), 80)); // Text için yer açtık

        String[] sayfaAdlari = {"Giriş", "Bilet Al", "Biletler", "Ödeme", "Özet"};
        
        JPanel container = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 5));
        container.setOpaque(false);

        for (int i = 1; i <= 5; i++) {
            final int stepNum = i;
            String stepName = sayfaAdlari[i-1];
            
            // Buton boyutunu büyüttük: icon + text
            JButton btn = new JButton(String.valueOf(i)) {
                @Override
                protected void paintComponent(Graphics g) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                    boolean isActive = (stepNum == aktifSayfa);
                    boolean isAccessible = sayfayaErisimVar(stepNum);
                    
                    int circleSize = 32;
                    int xCircle = (getWidth() - circleSize) / 2;
                    int yCircle = 5;

                    // Daire çizimi
                    if (isActive) {
                        g2.setColor(TemaYonetici.getAnaRenk());
                    } else if (isAccessible) {
                        g2.setColor(TemaYonetici.getPanelRenk());
                    } else {
                        g2.setColor(Color.LIGHT_GRAY);
                    }
                    g2.fillOval(xCircle, yCircle, circleSize, circleSize);
                    
                    // Seçili halkası
                    if (isActive) {
                        g2.setColor(TemaYonetici.getBorderRenk());
                        g2.setStroke(new BasicStroke(2));
                        g2.drawOval(xCircle+1, yCircle+1, circleSize-3, circleSize-3);
                    }

                    // Numara Text
                    g2.setColor(isActive ? Color.WHITE : TemaYonetici.getYaziRenk());
                    g2.setFont(new Font("SansSerif", Font.BOLD, 13));
                    FontMetrics fm = g2.getFontMetrics();
                    String num = getText();
                    g2.drawString(num, xCircle + (circleSize - fm.stringWidth(num))/2, yCircle + 21);

                    // Label Text (Aşağıya)
                    g2.setFont(new Font("SansSerif", isActive ? Font.BOLD : Font.PLAIN, 11));
                    g2.setColor(isActive ? TemaYonetici.getAnaRenk() : TemaYonetici.getYaziRenk());
                    FontMetrics fm2 = g2.getFontMetrics();
                    int textW = fm2.stringWidth(stepName);
                    g2.drawString(stepName, (getWidth() - textW)/2, yCircle + circleSize + 15);
                    
                    g2.dispose();
                }
            };

            btn.setText(String.valueOf(i));
            btn.setPreferredSize(new Dimension(80, 60)); // Text sığsın diye geniş
            btn.setContentAreaFilled(false);
            btn.setFocusPainted(false);
            btn.setBorderPainted(false);
            btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

            btn.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    if (stepNum != aktifSayfa) {
                        if (sayfayaErisimVar(stepNum)) {
                            sayfaAc(stepNum);
                            parent.dispose();
                        } else {
                            gosterErisimHatasi(stepNum);
                        }
                    }
                }
            });
            
            container.add(btn);
            
            // Çizgi
            if (i < 5) {
                JPanel line = new JPanel();
                line.setPreferredSize(new Dimension(30, 2)); // Çizgi boyu
                // Çizgiyi yukarı (daire hizasına) kaldır
                line.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0)); 
                line.setOpaque(false); // Panel background gözüksün
                
                // Çizim panel
                JPanel lineDraw = new JPanel() {
                    @Override
                    protected void paintComponent(Graphics g) {
                       super.paintComponent(g);
                       g.setColor((sayfayaErisimVar(stepNum+1) || sayfayaErisimVar(stepNum)) ? TemaYonetici.getBorderRenk() : Color.LIGHT_GRAY);
                       g.fillRect(0, 20, getWidth(), 2);
                    }
                };
                lineDraw.setPreferredSize(new Dimension(40, 40));
                
                container.add(lineDraw);
            }
        }
        
        add(container);
    }

    /**
     * Sayfaya erişim kontrolü
     */
    private boolean sayfayaErisimVar(int sayfa) {
        Yolcu yolcu = Bilet_Alim_Sayfasi.getAktifYolcu();
        boolean yolcuBilgisiVar = yolcu != null && 
                                   yolcu.getIsim() != null && !yolcu.getIsim().trim().isEmpty() &&
                                   yolcu.getSoyisim() != null && !yolcu.getSoyisim().trim().isEmpty();
        
        switch (sayfa) {
            case 1: // Giriş - her zaman erişilebilir
                return true;
            case 2: // Bilet Al - her zaman erişilebilir
                return true;
            case 3: // Biletler - yolcu bilgisi gerekli
                return yolcuBilgisiVar;
            case 4: // Ödeme - yolcu bilgisi ve bilet gerekli
                return yolcuBilgisiVar && yolcu.getBilet() != null;
            case 5: // Özet - ödeme tamamlanmış olmalı
                return odemeTamamlandi;
            default:
                return false;
        }
    }

    /**
     * Erişim hatası mesajı göster
     */
    private void gosterErisimHatasi(int sayfa) {
        String mesaj = switch (sayfa) {
            case 3 -> "Önce yolcu bilgilerini doldurun!";
            case 4 -> "Önce bilet bilgilerini tamamlayın!";
            case 5 -> "Bu sayfayı görmek için ödeme yapmanız gerekiyor.";
            default -> "Bu sayfaya şu an erişemezsiniz.";
        };
        
        UyariDialog.uyari((Component) this.getParent(), mesaj, "Erişim Engeli");
    }

    private void sayfaAc(int sayfa) {
        switch (sayfa) {
            case 1 -> new Giris_Sayfasi().setVisible(true);
            case 2 -> new Bilet_Alim_Sayfasi().setVisible(true);
            case 3 -> new Uygun_Bilet_Goruntuleme_Sayfasi().setVisible(true);
            case 4 -> new Odeme_Yontemi_Secimi().setVisible(true);
            case 5 -> new Bilet_Bilgilerini_Goruntuleme().setVisible(true);
        }
    }

    // Static metodlar - sayfa durumunu güncellemek için
    public static void biletAlimTamamlandi() {
        biletAlimTamamlandi = true;
    }

    public static void biletSecildi() {
        biletSecildi = true;
    }

    public static void odemeTamamlandi() {
        odemeTamamlandi = true;
    }

    public static void sifirla() {
        biletAlimTamamlandi = false;
        biletSecildi = false;
        odemeTamamlandi = false;
    }
}
