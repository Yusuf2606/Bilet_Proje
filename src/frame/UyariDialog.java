package frame;

import javax.swing.*;
import java.awt.*;

/**
 * Tema uyumlu dialog mesajları
 */
public class UyariDialog {

    /**
     * Tema uyumlu bilgi mesajı göster
     */
    public static void bilgi(Component parent, String mesaj, String baslik) {
        goster(parent, mesaj, baslik, JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Tema uyumlu uyarı mesajı göster
     */
    public static void uyari(Component parent, String mesaj, String baslik) {
        goster(parent, mesaj, baslik, JOptionPane.WARNING_MESSAGE);
    }

    /**
     * Tema uyumlu hata mesajı göster
     */
    public static void hata(Component parent, String mesaj, String baslik) {
        goster(parent, mesaj, baslik, JOptionPane.ERROR_MESSAGE);
    }

    /**
     * Tema uyumlu onay mesajı göster
     */
    public static boolean onay(Component parent, String mesaj, String baslik) {
        temaAyarla();
        int result = JOptionPane.showConfirmDialog(parent, mesaj, baslik, JOptionPane.YES_NO_OPTION);
        return result == JOptionPane.YES_OPTION;
    }

    private static void goster(Component parent, String mesaj, String baslik, int tip) {
        temaAyarla();
        JOptionPane.showMessageDialog(parent, mesaj, baslik, tip);
    }

    /**
     * JOptionPane temalarını ayarla
     */
    public static void temaAyarla() {
        Color arkaplan = TemaYonetici.getPanelRenk();
        Color yaziRenk = TemaYonetici.getYaziRenk();
        Color butonArkaplan = TemaYonetici.getAnaRenk();
        
        UIManager.put("OptionPane.background", arkaplan);
        UIManager.put("Panel.background", arkaplan);
        UIManager.put("OptionPane.messageForeground", yaziRenk);
        UIManager.put("OptionPane.messageFont", new Font("SansSerif", Font.PLAIN, 13));
        UIManager.put("Button.background", butonArkaplan);
        UIManager.put("Button.foreground", Color.WHITE);
        UIManager.put("Button.font", new Font("SansSerif", Font.BOLD, 12));
        
        // Türkçe buton metinleri
        UIManager.put("OptionPane.okButtonText", "Tamam");
        UIManager.put("OptionPane.yesButtonText", "Evet");
        UIManager.put("OptionPane.noButtonText", "Hayır");
        UIManager.put("OptionPane.cancelButtonText", "İptal");
    }
}
