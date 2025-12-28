package frame;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * Ödeme Yöntemi Seçimi
 */
public class Odeme_Yontemi_Secimi extends JFrame {

    private ButtonGroup group;
    private JRadioButton kartRadio, havaleRadio, nakitRadio;

    public Odeme_Yontemi_Secimi() {
        Color anaRenk = TemaYonetici.getAnaRenk();
        Color arkaplan = TemaYonetici.getArkaplanRenk();
        Color yaziRenk = TemaYonetici.getYaziRenk();
        Color panelRenk = TemaYonetici.getPanelRenk();
        Color borderRenk = TemaYonetici.getBorderRenk();

        setTitle("Ödeme Yöntemi");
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
        JLabel baslik = new JLabel("Ödeme Yöntemi Seçin", SwingConstants.CENTER);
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

        JLabel infoLabel = new JLabel("Lütfen aşağıdan bir ödeme yöntemi seçiniz:", SwingConstants.CENTER);
        infoLabel.setFont(new Font("SansSerif", Font.PLAIN, 14));
        infoLabel.setForeground(yaziRenk);
        infoLabel.setBounds(0, 30, 950, 20);
        contentPanel.add(infoLabel);

        // Ödeme Yöntemi Butonları (Kart gibi görünüm)
        int cardW = 220;
        int cardH = 220;
        int startX = (950 - (cardW * 3 + 40)) / 2;
        int y = 80;

        ButtonGroup bg = new ButtonGroup();
        
        JToggleButton btnKart = createPaymentCard("Kredi/Banka Kartı", "💳", startX, y, cardW, cardH, panelRenk, yaziRenk, borderRenk);
        JToggleButton btnHavale = createPaymentCard("Havale/EFT", "🏦", startX + cardW + 20, y, cardW, cardH, panelRenk, yaziRenk, borderRenk);
        JToggleButton btnNakit = createPaymentCard("Nakit", "💵", startX + (cardW + 20) * 2, y, cardW, cardH, panelRenk, yaziRenk, borderRenk);

        btnKart.setSelected(true);

        bg.add(btnKart);
        bg.add(btnHavale);
        bg.add(btnNakit);

        contentPanel.add(btnKart);
        contentPanel.add(btnHavale);
        contentPanel.add(btnNakit);

        // Butonlar
        JButton geriBtn = createButton("Geri", 350, 450, false, anaRenk, panelRenk, yaziRenk, borderRenk); // Ortalandı
        geriBtn.addActionListener(e -> { new Bilet_Alim_Sayfasi().setVisible(true); dispose(); });
        contentPanel.add(geriBtn);

        JButton devamBtn = createButton("Devam", 490, 450, true, anaRenk, panelRenk, yaziRenk, borderRenk); // Ortalandı
        
        ActionListener devamAction = e -> {
            String yontem = btnKart.isSelected() ? "KART" : btnHavale.isSelected() ? "HAVALE" : "NAKIT";
            new Odeme_Ekrani(yontem).setVisible(true);
            dispose();
        };

        devamBtn.addActionListener(devamAction);
        contentPanel.add(devamBtn);

        mainPanel.add(contentPanel, BorderLayout.CENTER);
        mainPanel.add(new NavigasyonPanel(this, 4), BorderLayout.SOUTH);
        setContentPane(mainPanel);

        getRootPane().registerKeyboardAction(devamAction,
            KeyStroke.getKeyStroke(KeyEvent.VK_ENTER, 0), JComponent.WHEN_IN_FOCUSED_WINDOW);
        getRootPane().registerKeyboardAction(e -> { new Bilet_Alim_Sayfasi().setVisible(true); dispose(); },
            KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0), JComponent.WHEN_IN_FOCUSED_WINDOW);
    }

    private JToggleButton createPaymentCard(String title, String icon, int x, int y, int w, int h, Color bg, Color fg, Color border) {
        JToggleButton btn = new JToggleButton("<html><center><div style='font-size: 40px;'>" + icon + "</div><br><div style='font-size: 14px; font-weight: bold;'>" + title + "</div></center></html>") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                if (isSelected()) {
                    g2.setColor(TemaYonetici.getAnaRenk());
                    g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                    setForeground(Color.WHITE);
                } else {
                    g2.setColor(bg);
                    g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                    setForeground(fg);
                    // Border only when not selected
                    g2.setColor(border);
                    g2.setStroke(new BasicStroke(2));
                    g2.drawRoundRect(1, 1, getWidth()-2, getHeight()-2, 20, 20);
                }
                
                super.paintComponent(g);
                g2.dispose();
            }
        };
        btn.setBounds(x, y, w, h);
        btn.setFocusPainted(false);
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setHorizontalTextPosition(SwingConstants.CENTER);
        btn.setVerticalTextPosition(SwingConstants.CENTER);
        return btn;
    }

    private JButton createButton(String text, int x, int y, boolean primary, Color ana, Color panel, Color yazi, Color border) {
        JButton btn = new JButton(text) {
             @Override
             protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                if (getModel().isPressed()) {
                    g2.setColor(primary ? ana.darker() : panel.darker());
                } else if (getModel().isRollover()) {
                    g2.setColor(primary ? ana.brighter() : new Color(245, 245, 245));
                } else {
                    g2.setColor(primary ? ana : panel);
                }
                
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
                
                // Border
                if (!primary) {
                    g2.setColor(border);
                    g2.setStroke(new BasicStroke(1.5f));
                    g2.drawRoundRect(0, 0, getWidth()-1, getHeight()-1, 30, 30);
                }
                
                // Text
                FontMetrics fm = g2.getFontMetrics();
                int tw = fm.stringWidth(getText());
                int th = fm.getAscent();
                g2.setColor(primary ? Color.WHITE : yazi);
                g2.setFont(getFont());
                g2.drawString(getText(), (getWidth()-tw)/2, (getHeight()+th)/2 - 3);
                
                g2.dispose();
             }
        };
        btn.setBounds(x, y, 110, 40); // Daha büyük
        btn.setFont(new Font("SansSerif", Font.BOLD, 14));
        btn.setFocusPainted(false);
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    public static void main(String[] args) { SwingUtilities.invokeLater(() -> new Odeme_Yontemi_Secimi().setVisible(true)); }
}
