package projeicindosya;

import frame.Giris_Sayfasi;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 * Ana uygulama sınıfı - Giriş noktası
 */
public class ProjeIcinDosya {

    public static void main(String[] args) {
        // Look and Feel ayarla
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}
        
        // Uygulamayı başlat
        SwingUtilities.invokeLater(() -> {
            new Giris_Sayfasi().setVisible(true);
        });
    }
}
