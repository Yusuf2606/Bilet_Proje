package frame;

import javax.swing.*;
import java.awt.*;

/**
 * Tema yönetimi - Dark/Light mode
 */
public class TemaYonetici {
    
    private static boolean darkMode = false;
    
    // Light tema renkleri
    public static final Color LIGHT_ANA = new Color(41, 128, 185);
    public static final Color LIGHT_ARKAPLAN = new Color(236, 240, 241);
    public static final Color LIGHT_YAZI = new Color(44, 62, 80);
    public static final Color LIGHT_PANEL = Color.WHITE;
    public static final Color LIGHT_BORDER = new Color(189, 195, 199);
    public static final Color LIGHT_BASARI = new Color(39, 174, 96);
    
    // Dark tema renkleri
    public static final Color DARK_ANA = new Color(52, 73, 94);
    public static final Color DARK_ARKAPLAN = new Color(30, 30, 30);
    public static final Color DARK_YAZI = new Color(236, 240, 241);
    public static final Color DARK_PANEL = new Color(45, 45, 45);
    public static final Color DARK_BORDER = new Color(70, 70, 70);
    public static final Color DARK_BASARI = new Color(46, 204, 113);
    
    public static boolean isDarkMode() {
        return darkMode;
    }
    
    public static void setDarkMode(boolean dark) {
        darkMode = dark;
    }
    
    public static void toggleDarkMode() {
        darkMode = !darkMode;
    }
    
    // Tema renklerini döndür
    public static Color getAnaRenk() {
        return darkMode ? DARK_ANA : LIGHT_ANA;
    }
    
    public static Color getArkaplanRenk() {
        return darkMode ? DARK_ARKAPLAN : LIGHT_ARKAPLAN;
    }
    
    public static Color getYaziRenk() {
        return darkMode ? DARK_YAZI : LIGHT_YAZI;
    }
    
    public static Color getPanelRenk() {
        return darkMode ? DARK_PANEL : LIGHT_PANEL;
    }
    
    public static Color getBorderRenk() {
        return darkMode ? DARK_BORDER : LIGHT_BORDER;
    }
    
    public static Color getBasariRenk() {
        return darkMode ? DARK_BASARI : LIGHT_BASARI;
    }
    
    /**
     * Dark mode toggle butonu oluşturur
     */
    public static JButton createDarkModeButton(JFrame parent) {
        // Emoji yerine metin kullan (emoji bazı sistemlerde görünmeyebilir)
        String btnText = darkMode ? "Açık" : "Koyu";
        JButton btn = new JButton(btnText);
        btn.setFont(new Font("SansSerif", Font.BOLD, 11));
        btn.setPreferredSize(new Dimension(50, 28));
        
        // Açık temada koyu arka plan, koyu temada açık arka plan
        if (darkMode) {
            btn.setBackground(new Color(236, 240, 241)); // Açık renk
            btn.setForeground(new Color(44, 62, 80));    // Koyu yazı
            btn.setBorder(BorderFactory.createLineBorder(new Color(189, 195, 199)));
        } else {
            btn.setBackground(new Color(44, 62, 80));    // Koyu arka plan
            btn.setForeground(Color.WHITE);              // Beyaz yazı
            btn.setBorder(BorderFactory.createEmptyBorder(2, 6, 2, 6));
        }
        
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setToolTipText(darkMode ? "Açık Temaya Geç" : "Koyu Temaya Geç");
        
        btn.addActionListener(e -> {
            toggleDarkMode();
            String className = parent.getClass().getSimpleName();
            parent.dispose();
            SwingUtilities.invokeLater(() -> {
                try {
                    switch (className) {
                        case "Giris_Sayfasi" -> new Giris_Sayfasi().setVisible(true);
                        case "Bilet_Alim_Sayfasi" -> new Bilet_Alim_Sayfasi().setVisible(true);
                        case "Uygun_Bilet_Goruntuleme_Sayfasi" -> new Uygun_Bilet_Goruntuleme_Sayfasi().setVisible(true);
                        case "Odeme_Yontemi_Secimi" -> new Odeme_Yontemi_Secimi().setVisible(true);
                        case "Odeme_Ekrani" -> new Odeme_Ekrani().setVisible(true);
                        case "Bilet_Bilgilerini_Goruntuleme" -> new Bilet_Bilgilerini_Goruntuleme().setVisible(true);
                    }
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            });
        });
        
        return btn;
    }
}
