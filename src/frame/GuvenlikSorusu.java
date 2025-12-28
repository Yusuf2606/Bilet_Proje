package frame;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

/**
 * Ödeme güvenliği için matematik sorusu dialog.
 * 4 işlem (toplama, çıkarma, çarpma, bölme) ile güvenlik doğrulaması.
 */
public class GuvenlikSorusu extends JDialog {

    private boolean dogrulandi = false;
    private JTextField cevapField;
    private JLabel soruLabel;
    private int dogruCevap;
    private int denemeSayisi = 0;
    private static final int MAX_DENEME = 3;

    public GuvenlikSorusu(JFrame parent) {
        super(parent, "Güvenlik Doğrulaması", true);
        
        setSize(400, 200);
        setLocationRelativeTo(parent);
        setResizable(false);
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        
        initComponents();
        yeniSoruOlustur();
    }

    private void initComponents() {
        JPanel panel = new JPanel(null);
        panel.setBackground(new Color(245, 245, 245));

        JLabel baslik = new JLabel("Lütfen aşağıdaki soruyu cevaplayın:", SwingConstants.CENTER);
        baslik.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        baslik.setBounds(50, 20, 300, 20);
        panel.add(baslik);

        soruLabel = new JLabel("", SwingConstants.CENTER);
        soruLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        soruLabel.setBounds(50, 50, 300, 40);
        panel.add(soruLabel);

        cevapField = new JTextField();
        cevapField.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        cevapField.setHorizontalAlignment(JTextField.CENTER);
        cevapField.setBounds(140, 100, 120, 35);
        panel.add(cevapField);

        JButton dogrulaBtn = new JButton("Doğrula");
        dogrulaBtn.setBounds(100, 145, 90, 30);
        panel.add(dogrulaBtn);

        JButton iptalBtn = new JButton("İptal");
        iptalBtn.setBounds(210, 145, 90, 30);
        panel.add(iptalBtn);

        // Enter tuşu ile doğrulama (Key Event)
        cevapField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    cevapKontrol();
                } else if (e.getKeyCode() == KeyEvent.VK_ESCAPE) {
                    iptalEt();
                }
            }
        });

        dogrulaBtn.addActionListener(e -> cevapKontrol());
        iptalBtn.addActionListener(e -> iptalEt());

        // ESC tuşu ile iptal
        getRootPane().registerKeyboardAction(
            e -> iptalEt(),
            KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0),
            JComponent.WHEN_IN_FOCUSED_WINDOW
        );

        setContentPane(panel);
    }

    private void yeniSoruOlustur() {
        Random rand = new Random();
        int islem = rand.nextInt(4); // 0: +, 1: -, 2: *, 3: /
        int a, b;
        String islemStr;

        switch (islem) {
            case 0 -> { // Toplama
                a = rand.nextInt(50) + 1;
                b = rand.nextInt(50) + 1;
                dogruCevap = a + b;
                islemStr = "+";
            }
            case 1 -> { // Çıkarma
                a = rand.nextInt(50) + 10;
                b = rand.nextInt(a);
                dogruCevap = a - b;
                islemStr = "-";
            }
            case 2 -> { // Çarpma
                a = rand.nextInt(10) + 1;
                b = rand.nextInt(10) + 1;
                dogruCevap = a * b;
                islemStr = "×";
            }
            default -> { // Bölme
                b = rand.nextInt(9) + 2;
                dogruCevap = rand.nextInt(10) + 1;
                a = b * dogruCevap;
                islemStr = "÷";
            }
        }

        soruLabel.setText(a + " " + islemStr + " " + b + " = ?");
        cevapField.setText("");
        cevapField.requestFocus();
    }

    private void cevapKontrol() {
        try {
            int cevap = Integer.parseInt(cevapField.getText().trim());
            
            if (cevap == dogruCevap) {
                dogrulandi = true;
                dispose();
            } else {
                denemeSayisi++;
                if (denemeSayisi >= MAX_DENEME) {
                    JOptionPane.showMessageDialog(this,
                        "Çok fazla yanlış deneme. İşlem iptal edildi.",
                        "Hata",
                        JOptionPane.ERROR_MESSAGE);
                    dogrulandi = false;
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(this,
                        "Yanlış cevap! Kalan deneme: " + (MAX_DENEME - denemeSayisi),
                        "Uyarı",
                        JOptionPane.WARNING_MESSAGE);
                    yeniSoruOlustur();
                }
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                "Lütfen geçerli bir sayı girin!",
                "Uyarı",
                JOptionPane.WARNING_MESSAGE);
        }
    }

    private void iptalEt() {
        dogrulandi = false;
        dispose();
    }

    /**
     * Dialog'u gösterir ve doğrulama sonucunu döndürür.
     */
    public boolean dogrulamaGoster() {
        setVisible(true);
        return dogrulandi;
    }

    /**
     * Statik metod - kolay kullanım için.
     */
    public static boolean guvenlikKontrol(JFrame parent) {
        GuvenlikSorusu dialog = new GuvenlikSorusu(parent);
        return dialog.dogrulamaGoster();
    }
}
