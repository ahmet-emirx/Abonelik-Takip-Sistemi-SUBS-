package subs;

import com.formdev.flatlaf.FlatLightLaf;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Line2D;
import java.awt.geom.Path2D;
import java.awt.geom.RoundRectangle2D;

public class GirisEkrani extends JFrame {

    private final Veritabani db;
    private final JTextField kullaniciAlani;
    private final JPasswordField parolaAlani;
    private final JLabel bilgiMesaji;
    private final JButton gonderButonu;
    private final JButton sekmeGiris;
    private final JButton sekmeKayit;
    private boolean kayitModu = false;

    public static void main(String[] args) {
        try {
            FlatLightLaf.setup();
            UIManager.put("Button.arc", 12);
            UIManager.put("Component.arc", 10);
            UIManager.put("TextComponent.arc", 10);
            UIManager.put("defaultFont", new Font("SansSerif", Font.PLAIN, 13));
        } catch (Exception ignored) {
        }

        Veritabani db = new Veritabani();
        db.tablolariOlustur();

        SwingUtilities.invokeLater(() -> new GirisEkrani(db).setVisible(true));
    }

    public GirisEkrani(Veritabani db) {
        this.db = db;
        setTitle("subs • Abonelik Takip");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(940, 570);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel anaPanel = new JPanel(new GridLayout(1, 2));


        AnimasyonluVitrin solPanel = new AnimasyonluVitrin();


        JPanel sagPanel = new JPanel(new BorderLayout());
        sagPanel.setBackground(new Color(250, 249, 255));
        sagPanel.setBorder(new EmptyBorder(42, 46, 36, 46));

        JPanel sekmeKutu = new JPanel(new GridLayout(1, 2, 4, 0)) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(237, 233, 254));
                g2.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 12, 12));
                g2.dispose();
            }
        };
        sekmeKutu.setOpaque(false);
        sekmeKutu.setBorder(new EmptyBorder(4, 4, 4, 4));
        sekmeKutu.setPreferredSize(new Dimension(0, 42));

        sekmeGiris = new JButton("Giriş Yap");
        sekmeKayit = new JButton("Kayıt Ol");
        sekmeStil(sekmeGiris, true);
        sekmeStil(sekmeKayit, false);
        sekmeKutu.add(sekmeGiris);
        sekmeKutu.add(sekmeKayit);

        JLabel formBaslik = new JLabel("subs'a Hoş Geldin");
        formBaslik.setFont(new Font("SansSerif", Font.BOLD, 23));
        formBaslik.setForeground(new Color(30, 27, 75));
        formBaslik.setBorder(new EmptyBorder(26, 0, 4, 0));

        JLabel formAlt = new JLabel("Aboneliklerini ve aylık bütçeni tek yerden yönet.");
        formAlt.setFont(new Font("SansSerif", Font.PLAIN, 13));
        formAlt.setForeground(new Color(100, 116, 139));

        JPanel ustForm = new JPanel();
        ustForm.setLayout(new BoxLayout(ustForm, BoxLayout.Y_AXIS));
        ustForm.setOpaque(false);
        sekmeKutu.setAlignmentX(Component.LEFT_ALIGNMENT);
        formBaslik.setAlignmentX(Component.LEFT_ALIGNMENT);
        formAlt.setAlignmentX(Component.LEFT_ALIGNMENT);
        ustForm.add(sekmeKutu);
        ustForm.add(formBaslik);
        ustForm.add(formAlt);
        sagPanel.add(ustForm, BorderLayout.NORTH);

        JPanel alanlar = new JPanel();
        alanlar.setLayout(new BoxLayout(alanlar, BoxLayout.Y_AXIS));
        alanlar.setOpaque(false);
        alanlar.setBorder(new EmptyBorder(24, 0, 10, 0));

        kullaniciAlani = new JTextField();
        kullaniciAlani.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        kullaniciAlani.putClientProperty("JTextField.placeholderText", "Kullanıcı adınız");
        kullaniciAlani.setAlignmentX(Component.LEFT_ALIGNMENT);

        parolaAlani = new JPasswordField();
        parolaAlani.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        parolaAlani.putClientProperty("JTextField.placeholderText", "••••••••");
        parolaAlani.putClientProperty("FlatLaf.style", "showRevealButton: true");
        parolaAlani.setAlignmentX(Component.LEFT_ALIGNMENT);

        bilgiMesaji = new JLabel(" ");
        bilgiMesaji.setFont(new Font("SansSerif", Font.PLAIN, 12));
        bilgiMesaji.setBorder(new EmptyBorder(10, 0, 0, 0));
        bilgiMesaji.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel kLbl = new JLabel("Kullanıcı Adı");
        kLbl.setFont(new Font("SansSerif", Font.BOLD, 12));
        kLbl.setForeground(new Color(49, 46, 129));
        kLbl.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel pLbl = new JLabel("Parola");
        pLbl.setFont(new Font("SansSerif", Font.BOLD, 12));
        pLbl.setForeground(new Color(49, 46, 129));
        pLbl.setBorder(new EmptyBorder(14, 0, 0, 0));
        pLbl.setAlignmentX(Component.LEFT_ALIGNMENT);

        alanlar.add(kLbl);
        alanlar.add(Box.createVerticalStrut(6));
        alanlar.add(kullaniciAlani);
        alanlar.add(pLbl);
        alanlar.add(Box.createVerticalStrut(6));
        alanlar.add(parolaAlani);
        alanlar.add(bilgiMesaji);
        sagPanel.add(alanlar, BorderLayout.CENTER);

        gonderButonu = new JButton("Giriş Yap");
        gonderButonu.setPreferredSize(new Dimension(0, 44));
        gonderButonu.setBackground(new Color(79, 70, 229));
        gonderButonu.setForeground(Color.WHITE);
        gonderButonu.setFont(new Font("SansSerif", Font.BOLD, 14));
        gonderButonu.setFocusPainted(false);
        gonderButonu.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        gonderButonu.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { gonderButonu.setBackground(new Color(124, 58, 237)); }
            public void mouseExited(MouseEvent e) { gonderButonu.setBackground(new Color(79, 70, 229)); }
        });
        sagPanel.add(gonderButonu, BorderLayout.SOUTH);

        sekmeGiris.addActionListener(e -> {
            kayitModu = false;
            sekmeStil(sekmeGiris, true);
            sekmeStil(sekmeKayit, false);
            formBaslik.setText("subs'a Hoş Geldin");
            formAlt.setText("Aboneliklerini ve aylık bütçeni tek yerden yönet.");
            gonderButonu.setText("Giriş Yap");
            bilgiMesaji.setText(" ");
        });

        sekmeKayit.addActionListener(e -> {
            kayitModu = true;
            sekmeStil(sekmeGiris, false);
            sekmeStil(sekmeKayit, true);
            formBaslik.setText("Yeni Hesap Oluştur");
            formAlt.setText("Saniyeler içinde kendi abonelik alanını kur.");
            gonderButonu.setText("Hesap Oluştur");
            bilgiMesaji.setText(" ");
        });

        gonderButonu.addActionListener(e -> formGonder());
        parolaAlani.addActionListener(e -> formGonder());

        anaPanel.add(solPanel);
        anaPanel.add(sagPanel);
        setContentPane(anaPanel);
    }

    private void sekmeStil(JButton btn, boolean aktif) {
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setFont(new Font("SansSerif", Font.BOLD, 13));
        btn.setBackground(aktif ? Color.WHITE : new Color(237, 233, 254));
        btn.setForeground(aktif ? new Color(79, 70, 229) : new Color(100, 116, 139));
    }

    private void formGonder() {
        String kAdi = kullaniciAlani.getText().trim();
        String parola = new String(parolaAlani.getPassword());

        if (kayitModu) {
            if (kAdi.length() < 3 || parola.length() < 4) {
                bilgiMesaji.setForeground(new Color(220, 38, 38));
                bilgiMesaji.setText("Kullanıcı adı en az 3, parola en az 4 karakter olmalıdır.");
                return;
            }
            if (db.kayitOl(kAdi, parola)) {
                sekmeGiris.doClick();
                kullaniciAlani.setText(kAdi);
                parolaAlani.setText("");
                bilgiMesaji.setForeground(new Color(16, 185, 129));
                bilgiMesaji.setText("Hesap oluşturuldu! Parolanızla giriş yapabilirsiniz.");
            } else {
                bilgiMesaji.setForeground(new Color(220, 38, 38));
                bilgiMesaji.setText("Bu kullanıcı adı zaten alınmış.");
            }
        } else {
            Veritabani.Kullanici kullanici = db.girisYap(kAdi, parola);
            if (kullanici != null) {
                dispose();
                SwingUtilities.invokeLater(() -> new AnaEkran(db, kullanici).setVisible(true));
            } else {
                bilgiMesaji.setForeground(new Color(220, 38, 38));
                bilgiMesaji.setText("Kullanıcı adı veya parola hatalı!");
            }
        }
    }


    private static class AnimasyonluVitrin extends JPanel {
        private double faz = 0;
        private double fareX = 220, fareY = 260;
        private double hedefX = 220, hedefY = 260;

        private final Icon[] ikonlar;
        private final String[] adlar = {"Netflix", "Spotify", "Disney+", "YouTube", "Exxen"};
        private final String[] kategoriler = {"TV & Dizi", "Müzik", "TV & Dizi", "Video & Müzik", "TV & Spor"};
        private final double[][] noktalar = {
                {0.10, 0.12}, {0.85, 0.10}, {0.45, 0.25}, {0.15, 0.45}, {0.88, 0.38},
                {0.35, 0.68}, {0.75, 0.72}, {0.12, 0.80}, {0.60, 0.55}, {0.48, 0.08}
        };

        public AnimasyonluVitrin() {
            String[] kodlar = {"NETFLIX", "SPOTIFY", "DISNEY", "YOUTUBE", "EXXEN"};
            ikonlar = new Icon[kodlar.length];
            for (int i = 0; i < kodlar.length; i++) {
                ikonlar[i] = Platformlar.platformLogosuCiz(kodlar[i], 38);
            }

            addMouseMotionListener(new MouseMotionAdapter() {
                @Override
                public void mouseMoved(MouseEvent e) {
                    hedefX = e.getX();
                    hedefY = e.getY();
                }
            });

            new Timer(16, e -> {
                faz += 0.032;
                fareX += (hedefX - fareX) * 0.09;
                fareY += (hedefY - fareY) * 0.09;
                repaint();
            }).start();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

            int w = getWidth(), h = getHeight();


            float ox = Math.max(0f, Math.min(1f, (float) fareX / Math.max(1, w)));
            float oy = Math.max(0f, Math.min(1f, (float) fareY / Math.max(1, h)));
            Color c1 = new Color(26 + Math.round(ox * 45), 24, 86 + Math.round(oy * 65));
            Color c2 = new Color(88 + Math.round((1 - ox) * 55), 28 + Math.round(oy * 30), 135 + Math.round(ox * 45));
            g2.setPaint(new GradientPaint(0, 0, c1, w, h, c2));
            g2.fillRect(0, 0, w, h);


            cizDalga(g2, w, h, 0.72, 24, 0, new Color(139, 92, 246, 55));
            cizDalga(g2, w, h, 0.78, 18, 1.8, new Color(236, 72, 153, 45));
            cizDalga(g2, w, h, 0.84, 14, 3.4, new Color(56, 189, 248, 40));


            RadialGradientPaint isik = new RadialGradientPaint(
                    new Point((int) fareX, (int) fareY), 230f,
                    new float[]{0f, 0.5f, 1f},
                    new Color[]{new Color(236, 72, 153, 135), new Color(56, 189, 248, 65), new Color(99, 102, 241, 0)}
            );
            g2.setPaint(isik);
            g2.fillOval((int) fareX - 230, (int) fareY - 230, 460, 460);


            double[] pxArr = new double[noktalar.length];
            double[] pyArr = new double[noktalar.length];
            for (int i = 0; i < noktalar.length; i++) {
                pxArr[i] = w * noktalar[i][0] + Math.sin(faz + i) * 16;
                pyArr[i] = h * noktalar[i][1] + Math.cos(faz + i * 1.3) * 16;
            }
            for (int i = 0; i < noktalar.length; i++) {
                for (int j = i + 1; j < noktalar.length; j++) {
                    double d = Math.hypot(pxArr[i] - pxArr[j], pyArr[i] - pyArr[j]);
                    if (d < 160) {
                        int a = (int) ((1.0 - d / 160.0) * 70);
                        g2.setColor(new Color(199, 210, 254, a));
                        g2.setStroke(new BasicStroke(1.0f));
                        g2.draw(new Line2D.Double(pxArr[i], pyArr[i], pxArr[j], pyArr[j]));
                    }
                }
                double mesafe = Math.hypot(pxArr[i] - fareX, pyArr[i] - fareY);
                if (mesafe < 185) {
                    int alfa = (int) ((1.0 - mesafe / 185.0) * 180);
                    g2.setColor(new Color(165, 243, 252, alfa));
                    g2.setStroke(new BasicStroke(1.3f));
                    g2.draw(new Line2D.Double(pxArr[i], pyArr[i], fareX, fareY));
                }
                g2.setColor(new Color(255, 255, 255, 130));
                g2.fill(new Ellipse2D.Double(pxArr[i] - 3, pyArr[i] - 3, 6, 6));
            }


            double[][] konumlar = {
                    {0.10, 0.14}, {0.52, 0.09}, {0.24, 0.31}, {0.54, 0.38}, {0.16, 0.51}
            };
            for (int i = 0; i < adlar.length; i++) {
                double dx = (fareX - w / 2.0) * 0.085 * ((i % 2 == 0) ? 1 : -1);
                double dy = (fareY - h / 2.0) * 0.075;
                int x = (int) (w * konumlar[i][0] + dx);
                int y = (int) (h * konumlar[i][1] + Math.sin(faz + i * 1.2) * 9 + dy);
                int cw = 168, ch = 58;

                double kartMesafe = Math.hypot((x + cw / 2.0) - fareX, (y + ch / 2.0) - fareY);
                boolean yakin = kartMesafe < 125;

                g2.setColor(new Color(255, 255, 255, yakin ? 62 : 28));
                g2.fill(new RoundRectangle2D.Double(x, y, cw, ch, 16, 16));
                g2.setColor(new Color(255, 255, 255, yakin ? 195 : 70));
                g2.setStroke(new BasicStroke(yakin ? 1.8f : 1.0f));
                g2.draw(new RoundRectangle2D.Double(x, y, cw, ch, 16, 16));

                ikonlar[i].paintIcon(this, g2, x + 10, y + 10);

                g2.setColor(Color.WHITE);
                g2.setFont(new Font("SansSerif", Font.BOLD, 12));
                g2.drawString(adlar[i], x + 58, y + 26);

                g2.setColor(new Color(224, 231, 255));
                g2.setFont(new Font("SansSerif", Font.PLAIN, 11));
                g2.drawString(kategoriler[i], x + 58, y + 43);
            }


            g2.setPaint(new GradientPaint(34, h - 84, new Color(236, 72, 153), 72, h - 46, new Color(99, 102, 241)));
            g2.fill(new RoundRectangle2D.Double(34, h - 82, 38, 38, 12, 12));
            g2.setColor(Color.WHITE);
            g2.setFont(new Font("SansSerif", Font.BOLD, 19));
            g2.drawString("S", 46, h - 56);

            g2.setFont(new Font("SansSerif", Font.BOLD, 24));
            g2.drawString("subs", 84, h - 62);

            g2.setColor(new Color(224, 231, 255));
            g2.setFont(new Font("SansSerif", Font.PLAIN, 12));
            g2.drawString("Renkli, Akıllı ve Modern Abonelik Takibi", 84, h - 44);

            g2.dispose();
        }

        private void cizDalga(Graphics2D g2, int w, int h, double bazOran, double genlik, double kayma, Color renk) {
            Path2D dalga = new Path2D.Double();
            double bazY = h * bazOran + (fareY - h / 2.0) * 0.04;
            dalga.moveTo(0, h);
            for (int x = 0; x <= w; x += 10) {
                double y = bazY + Math.sin(x * 0.014 + faz + kayma) * genlik;
                dalga.lineTo(x, y);
            }
            dalga.lineTo(w, h);
            dalga.closePath();
            g2.setColor(renk);
            g2.fill(dalga);
        }
    }
}
