package subs;

import com.formdev.flatlaf.FlatDarkLaf;
import com.formdev.flatlaf.FlatLightLaf;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import java.awt.geom.Arc2D;
import java.awt.geom.RoundRectangle2D;
import java.io.File;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.*;
import java.util.List;

public class AnaEkran extends JFrame {

    private static final Color ANA_RENK = new Color(99, 102, 241);
    private static final Color MOR = new Color(139, 92, 246);
    private static final Color YESIL = new Color(16, 185, 129);
    private static final Color KIRMIZI = new Color(244, 63, 94);
    private static final Color TURUNCU = new Color(245, 158, 11);

    private static final String[] AYLAR = {
            "01 - Ocak", "02 - Şubat", "03 - Mart", "04 - Nisan",
            "05 - Mayıs", "06 - Haziran", "07 - Temmuz", "08 - Ağustos",
            "09 - Eylül", "10 - Ekim", "11 - Kasım", "12 - Aralık"
    };

    private final Veritabani db;
    private final Veritabani.Kullanici kullanici;
    private boolean karanlikMod = false;

    private JPanel kokPanel, icerikPanel, uyariBanner;
    private JLabel baslikLbl, altBaslikLbl, uyariLbl;
    private JComboBox<Integer> yilSecici;
    private JComboBox<String> aySecici;
    private JTextField aramaKutusu;
    private JLabel toplamLbl, odenenLbl, kalanLbl, durumLbl;
    private HalkaGrafik halkaGrafik;
    private KategoriDagilimPanel kategoriPanel;
    private JPanel listeAlani;
    private JButton temaBtn, fTumu, fOdendi, fOdenmedi;
    private String aktifFiltre = "TUMU";

    public AnaEkran(Veritabani db, Veritabani.Kullanici kullanici) {
        this.db = db;
        this.kullanici = kullanici;

        setTitle("subs • Abonelik Paneli");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1140, 760);
        setMinimumSize(new Dimension(980, 650));
        setLocationRelativeTo(null);

        arayuzuKur();
        ekraniYenile();
    }

    private Color bgApp() { return karanlikMod ? new Color(18, 16, 30) : new Color(245, 243, 255); }
    private Color bgCard() { return karanlikMod ? new Color(28, 26, 46) : Color.WHITE; }
    private Color borderCol() { return karanlikMod ? new Color(55, 50, 86) : new Color(224, 220, 248); }
    private Color textMain() { return karanlikMod ? new Color(248, 250, 252) : new Color(30, 27, 75); }
    private Color textMuted() { return karanlikMod ? new Color(165, 180, 252) : new Color(100, 116, 139); }

    private void arayuzuKur() {
        kokPanel = new JPanel(new BorderLayout());
        kokPanel.setBackground(bgApp());


        JPanel kenar = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setPaint(new GradientPaint(0, 0, new Color(30, 27, 75), 0, getHeight(), new Color(88, 28, 135)));
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.dispose();
            }
        };
        kenar.setPreferredSize(new Dimension(245, 0));
        kenar.setBorder(new EmptyBorder(26, 20, 22, 20));

        JPanel ustKenar = new JPanel();
        ustKenar.setLayout(new BoxLayout(ustKenar, BoxLayout.Y_AXIS));
        ustKenar.setOpaque(false);

        JLabel marka = new JLabel("subs");
        marka.setFont(new Font("SansSerif", Font.BOLD, 26));
        marka.setForeground(Color.WHITE);
        JLabel altMarka = new JLabel("Abonelik Takip Sistemi");
        altMarka.setFont(new Font("SansSerif", Font.PLAIN, 12));
        altMarka.setForeground(new Color(199, 210, 254));
        altMarka.setBorder(new EmptyBorder(2, 0, 22, 0));

        JPanel profilKart = yuvarlakPanel(14, new Color(255, 255, 255, 24), new Color(255, 255, 255, 50));
        profilKart.setLayout(new BorderLayout(10, 0));
        profilKart.setBorder(new EmptyBorder(10, 12, 10, 12));
        profilKart.setMaximumSize(new Dimension(Integer.MAX_VALUE, 56));
        profilKart.setAlignmentX(Component.LEFT_ALIGNMENT);
        profilKart.add(new JLabel(Platformlar.ikonGetir(null, kullanici.kullaniciAdi, 36)), BorderLayout.WEST);

        JLabel kAdiLbl = new JLabel("<html><b>" + kullanici.kullaniciAdi + "</b><br><font color='#6ee7b7' size='2'>● Çevrimiçi</font></html>");
        kAdiLbl.setForeground(Color.WHITE);
        profilKart.add(kAdiLbl, BorderLayout.CENTER);

        ustKenar.add(marka);
        ustKenar.add(altMarka);
        ustKenar.add(profilKart);
        kenar.add(ustKenar, BorderLayout.NORTH);

        halkaGrafik = new HalkaGrafik();
        JPanel grafikKutu = yuvarlakPanel(16, new Color(255, 255, 255, 20), new Color(255, 255, 255, 45));
        grafikKutu.setLayout(new BorderLayout(0, 6));
        grafikKutu.setBorder(new EmptyBorder(14, 14, 14, 14));
        JLabel gBaslik = new JLabel("Aylık Ödeme Oranı", SwingConstants.CENTER);
        gBaslik.setForeground(new Color(224, 231, 255));
        gBaslik.setFont(new Font("SansSerif", Font.BOLD, 12));
        grafikKutu.add(gBaslik, BorderLayout.NORTH);
        grafikKutu.add(halkaGrafik, BorderLayout.CENTER);

        JPanel ortaKenar = new JPanel(new BorderLayout());
        ortaKenar.setOpaque(false);
        ortaKenar.setBorder(new EmptyBorder(22, 0, 22, 0));
        ortaKenar.add(grafikKutu, BorderLayout.NORTH);
        kenar.add(ortaKenar, BorderLayout.CENTER);

        JPanel altKenar = new JPanel(new GridLayout(2, 1, 0, 8));
        altKenar.setOpaque(false);

        temaBtn = butonYap("🌙 Karanlık Mod", new Color(255, 255, 255, 32), Color.WHITE);
        temaBtn.setPreferredSize(new Dimension(0, 38));
        temaBtn.addActionListener(e -> temaDegistir());

        JButton cikisBtn = butonYap("Çıkış Yap", new Color(244, 63, 94, 190), Color.WHITE);
        cikisBtn.setPreferredSize(new Dimension(0, 38));
        cikisBtn.addActionListener(e -> {
            dispose();
            SwingUtilities.invokeLater(() -> new GirisEkrani(db).setVisible(true));
        });

        altKenar.add(temaBtn);
        altKenar.add(cikisBtn);
        kenar.add(altKenar, BorderLayout.SOUTH);
        kokPanel.add(kenar, BorderLayout.WEST);


        icerikPanel = new JPanel(new BorderLayout(0, 14));
        icerikPanel.setBackground(bgApp());
        icerikPanel.setBorder(new EmptyBorder(20, 24, 18, 24));

        HareketliBanner ustBanner = new HareketliBanner();
        ustBanner.setLayout(new BorderLayout());
        ustBanner.setBorder(new EmptyBorder(16, 20, 16, 20));

        JPanel baslikKutu = new JPanel(new GridLayout(2, 1, 0, 2));
        baslikKutu.setOpaque(false);
        baslikLbl = new JLabel("Merhaba, " + kullanici.kullaniciAdi);
        baslikLbl.setFont(new Font("SansSerif", Font.BOLD, 21));
        baslikLbl.setForeground(Color.WHITE);
        altBaslikLbl = new JLabel("subs ile aboneliklerini, kategorilerini ve yaklaşan faturalarını yönet");
        altBaslikLbl.setFont(new Font("SansSerif", Font.PLAIN, 12));
        altBaslikLbl.setForeground(new Color(224, 231, 255));
        baslikKutu.add(baslikLbl);
        baslikKutu.add(altBaslikLbl);
        ustBanner.add(baslikKutu, BorderLayout.WEST);

        JPanel kontroller = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 4));
        kontroller.setOpaque(false);
        YearMonth simdi = YearMonth.now();
        yilSecici = new JComboBox<>();
        for (int y = simdi.getYear() + 1; y >= 2016; y--) yilSecici.addItem(y);
        yilSecici.setSelectedItem(simdi.getYear());
        yilSecici.setPreferredSize(new Dimension(85, 36));

        aySecici = new JComboBox<>(AYLAR);
        aySecici.setSelectedIndex(simdi.getMonthValue() - 1);
        aySecici.setPreferredSize(new Dimension(130, 36));

        JButton ekleBtn = butonYap("+ Platform Ekle", Color.WHITE, new Color(79, 70, 229));
        ekleBtn.setPreferredSize(new Dimension(145, 36));

        kontroller.add(yilSecici);
        kontroller.add(aySecici);
        kontroller.add(ekleBtn);
        ustBanner.add(kontroller, BorderLayout.EAST);

        uyariBanner = yuvarlakPanel(12, new Color(254, 243, 199), TURUNCU);
        uyariBanner.setLayout(new BorderLayout());
        uyariBanner.setBorder(new EmptyBorder(9, 14, 9, 14));
        uyariLbl = new JLabel();
        uyariLbl.setFont(new Font("SansSerif", Font.BOLD, 12));
        uyariLbl.setForeground(new Color(146, 64, 14));
        uyariBanner.add(uyariLbl, BorderLayout.CENTER);
        uyariBanner.setVisible(false);

        JPanel ozetGrid = new JPanel(new GridLayout(1, 4, 12, 0));
        ozetGrid.setOpaque(false);
        toplamLbl = degerEtiketi(new Color(67, 56, 202));
        odenenLbl = degerEtiketi(new Color(5, 150, 105));
        kalanLbl = degerEtiketi(new Color(225, 29, 72));
        durumLbl = degerEtiketi(new Color(124, 58, 237));

        ozetGrid.add(renkliOzetKarti("TOPLAM AYLIK", toplamLbl, new Color(238, 242, 255), new Color(199, 210, 254), ANA_RENK));
        ozetGrid.add(renkliOzetKarti("ÖDENEN TUTAR", odenenLbl, new Color(236, 253, 245), new Color(167, 243, 208), YESIL));
        ozetGrid.add(renkliOzetKarti("KALAN BORÇ", kalanLbl, new Color(255, 241, 242), new Color(254, 205, 211), KIRMIZI));
        ozetGrid.add(renkliOzetKarti("ÖDEME DURUMU", durumLbl, new Color(245, 243, 255), new Color(221, 214, 254), MOR));

        kategoriPanel = new KategoriDagilimPanel();

        JPanel filtreBar = new JPanel(new BorderLayout(12, 0));
        filtreBar.setOpaque(false);
        aramaKutusu = new JTextField();
        aramaKutusu.setPreferredSize(new Dimension(260, 36));
        aramaKutusu.putClientProperty("JTextField.placeholderText", "Aboneliklerinde ara...");

        JPanel filtreButonlari = new JPanel(new FlowLayout(FlowLayout.RIGHT, 6, 0));
        filtreButonlari.setOpaque(false);
        fTumu = butonYap("Tümü", ANA_RENK, Color.WHITE);
        fOdendi = butonYap("Ödenenler", bgCard(), textMain());
        fOdenmedi = butonYap("Ödenmeyenler", bgCard(), textMain());

        fTumu.addActionListener(e -> { aktifFiltre = "TUMU"; ekraniYenile(); });
        fOdendi.addActionListener(e -> { aktifFiltre = "ODENDI"; ekraniYenile(); });
        fOdenmedi.addActionListener(e -> { aktifFiltre = "ODENMEDI"; ekraniYenile(); });

        filtreButonlari.add(fTumu);
        filtreButonlari.add(fOdendi);
        filtreButonlari.add(fOdenmedi);
        filtreBar.add(aramaKutusu, BorderLayout.WEST);
        filtreBar.add(filtreButonlari, BorderLayout.EAST);

        JPanel kuzey = new JPanel();
        kuzey.setLayout(new BoxLayout(kuzey, BoxLayout.Y_AXIS));
        kuzey.setOpaque(false);
        ustBanner.setAlignmentX(Component.LEFT_ALIGNMENT);
        uyariBanner.setAlignmentX(Component.LEFT_ALIGNMENT);
        ozetGrid.setAlignmentX(Component.LEFT_ALIGNMENT);
        kategoriPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        filtreBar.setAlignmentX(Component.LEFT_ALIGNMENT);

        kuzey.add(ustBanner);
        kuzey.add(Box.createVerticalStrut(10));
        kuzey.add(uyariBanner);
        kuzey.add(Box.createVerticalStrut(10));
        kuzey.add(ozetGrid);
        kuzey.add(Box.createVerticalStrut(10));
        kuzey.add(kategoriPanel);
        kuzey.add(Box.createVerticalStrut(10));
        kuzey.add(filtreBar);
        icerikPanel.add(kuzey, BorderLayout.NORTH);

        listeAlani = new JPanel();
        listeAlani.setLayout(new BoxLayout(listeAlani, BoxLayout.Y_AXIS));
        listeAlani.setBackground(bgApp());

        JScrollPane kaydirma = new JScrollPane(listeAlani);
        kaydirma.setBorder(BorderFactory.createEmptyBorder());
        kaydirma.getViewport().setBackground(bgApp());
        kaydirma.getVerticalScrollBar().setUnitIncrement(16);
        icerikPanel.add(kaydirma, BorderLayout.CENTER);

        kokPanel.add(icerikPanel, BorderLayout.CENTER);

        yilSecici.addActionListener(e -> ekraniYenile());
        aySecici.addActionListener(e -> ekraniYenile());
        ekleBtn.addActionListener(e -> platformEklePenceresiAc());
        aramaKutusu.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { ekraniYenile(); }
            public void removeUpdate(DocumentEvent e) { ekraniYenile(); }
            public void changedUpdate(DocumentEvent e) { ekraniYenile(); }
        });

        setContentPane(kokPanel);
    }

    private void temaDegistir() {
        karanlikMod = !karanlikMod;
        try {
            if (karanlikMod) FlatDarkLaf.setup();
            else FlatLightLaf.setup();
            SwingUtilities.updateComponentTreeUI(this);
        } catch (Exception ignored) {
        }
        temaBtn.setText(karanlikMod ? "☀️ Aydınlık Mod" : "🌙 Karanlık Mod");
        kokPanel.setBackground(bgApp());
        icerikPanel.setBackground(bgApp());
        listeAlani.setBackground(bgApp());
        ((JScrollPane) icerikPanel.getComponent(1)).getViewport().setBackground(bgApp());
        ekraniYenile();
    }

    private String seciliYilAy() {
        return String.format("%04d-%02d", (Integer) yilSecici.getSelectedItem(), aySecici.getSelectedIndex() + 1);
    }

    private void ekraniYenile() {
        String ym = seciliYilAy();
        Veritabani.AylikOzet ozet = db.aylikOzetHesapla(kullanici.id, ym);

        toplamLbl.setForeground(karanlikMod ? new Color(165, 180, 252) : new Color(67, 56, 202));
        odenenLbl.setForeground(karanlikMod ? new Color(110, 231, 183) : new Color(5, 150, 105));
        kalanLbl.setForeground(karanlikMod ? new Color(253, 164, 175) : new Color(225, 29, 72));
        durumLbl.setForeground(karanlikMod ? new Color(216, 180, 254) : new Color(124, 58, 237));

        toplamLbl.setText(String.format("%.2f TL", ozet.toplamTutar));
        odenenLbl.setText(String.format("%.2f TL", ozet.odenenTutar));
        kalanLbl.setText(String.format("%.2f TL", ozet.kalanTutar));
        durumLbl.setText(ozet.odenenSayi + " / " + ozet.toplamSayi + " Ödendi");
        halkaGrafik.setYuzde(ozet.toplamSayi > 0 ? (ozet.odenenSayi * 100 / ozet.toplamSayi) : 0);

        fTumu.setBackground("TUMU".equals(aktifFiltre) ? ANA_RENK : bgCard());
        fTumu.setForeground("TUMU".equals(aktifFiltre) ? Color.WHITE : textMain());
        fOdendi.setBackground("ODENDI".equals(aktifFiltre) ? YESIL : bgCard());
        fOdendi.setForeground("ODENDI".equals(aktifFiltre) ? Color.WHITE : textMain());
        fOdenmedi.setBackground("ODENMEDI".equals(aktifFiltre) ? KIRMIZI : bgCard());
        fOdenmedi.setForeground("ODENMEDI".equals(aktifFiltre) ? Color.WHITE : textMain());

        List<Veritabani.Abonelik> abonelikler = db.abonelikleriGetir(kullanici.id);

        Map<String, Double> katToplam = new LinkedHashMap<>();
        List<String> yaklasanlar = new ArrayList<>();
        LocalDate bugun = LocalDate.now();
        String buAyStr = YearMonth.now().toString();

        for (Veritabani.Abonelik ab : abonelikler) {
            String kat = Platformlar.kategoriBul(ab.gorselYolu, ab.ad);
            katToplam.merge(kat, ab.aylikUcret, Double::sum);

            if (buAyStr.equals(ym) && !db.ayOdendiMi(ab.id, ym)) {
                int gunFarki = ab.faturaGunu - bugun.getDayOfMonth();
                if (gunFarki == 0) yaklasanlar.add(ab.ad + " (Bugün!)");
                else if (gunFarki > 0 && gunFarki <= 3) yaklasanlar.add(ab.ad + " (" + gunFarki + " gün kaldı)");
            }
        }
        kategoriPanel.guncelle(katToplam, ozet.toplamTutar);

        if (!yaklasanlar.isEmpty()) {
            uyariLbl.setText("🔔 Yaklaşan Ödeme Hatırlatıcısı: " + String.join("  •  ", yaklasanlar));
            uyariBanner.setVisible(true);
        } else {
            uyariBanner.setVisible(false);
        }

        listeAlani.removeAll();
        String arama = aramaKutusu.getText().trim().toLowerCase();
        int gosterilen = 0;

        for (Veritabani.Abonelik ab : abonelikler) {
            boolean odendi = db.ayOdendiMi(ab.id, ym);
            if (!arama.isEmpty() && !ab.ad.toLowerCase().contains(arama)) continue;
            if ("ODENDI".equals(aktifFiltre) && !odendi) continue;
            if ("ODENMEDI".equals(aktifFiltre) && odendi) continue;

            listeAlani.add(abonelikKartiOlustur(ab, ym, odendi, buAyStr, bugun));
            listeAlani.add(Box.createVerticalStrut(10));
            gosterilen++;
        }

        if (gosterilen == 0) {
            JPanel bosKart = yuvarlakPanel(16, bgCard(), borderCol());
            bosKart.setLayout(new GridBagLayout());
            bosKart.setMaximumSize(new Dimension(Integer.MAX_VALUE, 130));
            JLabel bosYazi = new JLabel("Gösterilecek abonelik bulunamadı. '+ Platform Ekle' ile ekleyebilirsiniz.");
            bosYazi.setForeground(textMuted());
            bosKart.add(bosYazi);
            listeAlani.add(bosKart);
        }

        listeAlani.revalidate();
        listeAlani.repaint();
    }

    private JPanel abonelikKartiOlustur(Veritabani.Abonelik ab, String ym, boolean odendi, String buAyStr, LocalDate bugun) {
        Color markaRengi = Platformlar.markaRengiBul(ab.gorselYolu);
        Color hoverBg = karanlikMod
                ? new Color(Math.min(255, bgCard().getRed() + 18), Math.min(255, bgCard().getGreen() + 16), Math.min(255, bgCard().getBlue() + 28))
                : new Color(
                        Math.max(225, (bgCard().getRed() * 9 + markaRengi.getRed()) / 10),
                        Math.max(225, (bgCard().getGreen() * 9 + markaRengi.getGreen()) / 10),
                        Math.max(225, (bgCard().getBlue() * 9 + markaRengi.getBlue()) / 10));

        YumusakKart kart = new YumusakKart(16, bgCard(), hoverBg, borderCol(), markaRengi, markaRengi);
        kart.setLayout(new BorderLayout(16, 0));
        kart.setMaximumSize(new Dimension(Integer.MAX_VALUE, 90));
        kart.setPreferredSize(new Dimension(700, 90));
        kart.setBorder(new EmptyBorder(12, 22, 12, 16));

        kart.add(new JLabel(Platformlar.ikonGetir(ab.gorselYolu, ab.ad, 56)), BorderLayout.WEST);

        String kat = Platformlar.kategoriBul(ab.gorselYolu, ab.ad);
        String yaklasanEtiket = "";
        if (buAyStr.equals(ym) && !odendi) {
            int fark = ab.faturaGunu - bugun.getDayOfMonth();
            if (fark == 0) yaklasanEtiket = "  •  <font color='#f59e0b'><b>⏰ Bugün son gün!</b></font>";
            else if (fark > 0 && fark <= 3) yaklasanEtiket = "  •  <font color='#f59e0b'><b>⏰ " + fark + " gün kaldı</b></font>";
        }

        JPanel orta = new JPanel(new GridLayout(2, 1, 0, 4));
        orta.setOpaque(false);
        orta.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        JLabel adLbl = new JLabel(ab.ad + "  •  " + kat);
        adLbl.setFont(new Font("SansSerif", Font.BOLD, 15));
        adLbl.setForeground(textMain());

        JLabel detayLbl = new JLabel(String.format(
                "<html>%.2f TL / ay  •  Her ayın %d. günü  •  Başlangıç: %s%s</html>",
                ab.aylikUcret, ab.faturaGunu, ab.baslangicTarihi.substring(0, 7), yaklasanEtiket));
        detayLbl.setFont(new Font("SansSerif", Font.PLAIN, 12));
        detayLbl.setForeground(textMuted());

        orta.add(adLbl);
        orta.add(detayLbl);
        orta.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                detayPenceresiAc(ab, ym);
            }
        });
        kart.add(orta, BorderLayout.CENTER);

        JPanel sag = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 13));
        sag.setOpaque(false);

        JButton durumBtn = butonYap(
                odendi ? "✓ Ödendi" : "Ödenmedi",
                odendi ? new Color(209, 250, 229) : new Color(254, 226, 226),
                odendi ? new Color(6, 95, 70) : new Color(153, 27, 27)
        );
        durumBtn.setPreferredSize(new Dimension(118, 36));
        durumBtn.addActionListener(e -> {
            db.odemeDurumuGuncelle(ab.id, ym, ab.aylikUcret, !odendi);
            ekraniYenile();
        });

        JButton gecmisBtn = butonYap("Geçmiş & Tarih", karanlikMod ? new Color(45, 42, 72) : new Color(237, 233, 254), karanlikMod ? Color.WHITE : new Color(79, 70, 229));
        gecmisBtn.setPreferredSize(new Dimension(125, 36));
        gecmisBtn.addActionListener(e -> detayPenceresiAc(ab, ym));

        sag.add(durumBtn);
        sag.add(gecmisBtn);
        kart.add(sag, BorderLayout.EAST);
        return kart;
    }


    private void platformEklePenceresiAc() {
        JDialog pencere = new JDialog(this, "subs • Platform Seç ve Ekle", true);
        pencere.setSize(860, 580);
        pencere.setLocationRelativeTo(this);
        pencere.setResizable(false);

        JPanel kok = new JPanel(new BorderLayout(16, 0));
        kok.setBackground(bgApp());
        kok.setBorder(new EmptyBorder(16, 18, 16, 18));

        final Platformlar.Platform[] secili = {Platformlar.LISTE.get(0)};
        final String[] ozelGorsel = {null};

        JPanel sol = new JPanel(new BorderLayout(0, 10));
        sol.setOpaque(false);
        JTextField arama = new JTextField();
        arama.setPreferredSize(new Dimension(0, 38));
        arama.putClientProperty("JTextField.placeholderText", "Platform ara (Netflix, ChatGPT, Spotify, MUBI...)");
        sol.add(arama, BorderLayout.NORTH);

        JPanel izgara = new JPanel(new GridLayout(0, 3, 10, 10));
        izgara.setBackground(bgApp());
        JScrollPane scroll = new JScrollPane(izgara);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.getViewport().setBackground(bgApp());
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        sol.add(scroll, BorderLayout.CENTER);

        JPanel sag = yuvarlakPanel(16, bgCard(), borderCol());
        sag.setPreferredSize(new Dimension(305, 0));
        sag.setLayout(new BorderLayout(0, 12));
        sag.setBorder(new EmptyBorder(18, 20, 18, 20));

        JLabel onizlemeIkon = new JLabel(Platformlar.platformLogosuCiz(secili[0].kod, 56));
        JTextField adAlani = new JTextField(secili[0].ad);
        JTextField ucretAlani = new JTextField();
        ucretAlani.putClientProperty("JTextField.placeholderText", "ör. 229.99");

        YearMonth simdi = YearMonth.now();
        JComboBox<Integer> basYil = new JComboBox<>();
        for (int y = simdi.getYear(); y >= 2016; y--) basYil.addItem(y);
        JComboBox<String> basAy = new JComboBox<>(AYLAR);
        basAy.setSelectedIndex(simdi.getMonthValue() - 1);
        JSpinner gunSpinner = new JSpinner(new SpinnerNumberModel(LocalDate.now().getDayOfMonth(), 1, 31, 1));

        JButton fotoBtn = new JButton("Özel Fotoğraf Seç");
        fotoBtn.addActionListener(e -> {
            JFileChooser fc = new JFileChooser();
            fc.setFileFilter(new FileNameExtensionFilter("Görseller (PNG, JPG)", "png", "jpg", "jpeg"));
            if (fc.showOpenDialog(pencere) == JFileChooser.APPROVE_OPTION) {
                File f = fc.getSelectedFile();
                ozelGorsel[0] = f.getAbsolutePath();
                onizlemeIkon.setIcon(Platformlar.ikonGetir(ozelGorsel[0], adAlani.getText(), 56));
            }
        });

        JPanel onizleme = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        onizleme.setOpaque(false);
        onizleme.add(onizlemeIkon);
        onizleme.add(fotoBtn);
        sag.add(onizleme, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridLayout(8, 1, 0, 4));
        form.setOpaque(false);
        form.add(new JLabel("Platform Adı:"));
        form.add(adAlani);
        form.add(new JLabel("Aylık Abonelik Ücreti (TL):"));
        form.add(ucretAlani);
        form.add(new JLabel("Başlangıç Yılı ve Ayı:"));
        JPanel tarihSatir = new JPanel(new GridLayout(1, 2, 6, 0));
        tarihSatir.setOpaque(false);
        tarihSatir.add(basYil);
        tarihSatir.add(basAy);
        form.add(tarihSatir);
        form.add(new JLabel("Fatura Kesim Günü (1-31):"));
        form.add(gunSpinner);
        sag.add(form, BorderLayout.CENTER);

        JButton kaydetBtn = butonYap("Listeye Ekle", ANA_RENK, Color.WHITE);
        kaydetBtn.setPreferredSize(new Dimension(0, 40));
        kaydetBtn.addActionListener(e -> {
            String ad = adAlani.getText().trim();
            String ucretTxt = ucretAlani.getText().trim().replace(",", ".");
            if (ad.isEmpty() || ucretTxt.isEmpty()) {
                JOptionPane.showMessageDialog(pencere, "Platform adı ve ücret boş bırakılamaz.");
                return;
            }
            try {
                double ucret = Double.parseDouble(ucretTxt);
                int yil = (Integer) basYil.getSelectedItem();
                int ay = basAy.getSelectedIndex() + 1;
                int gun = (Integer) gunSpinner.getValue();
                String basTarih = String.format("%04d-%02d-%02d", yil, ay, Math.min(gun, 28));
                String gorsel = (ozelGorsel[0] != null) ? ozelGorsel[0] : "BUILTIN:" + secili[0].kod;

                db.abonelikEkle(kullanici.id, ad, ucret, gorsel, basTarih, gun);
                pencere.dispose();
                ekraniYenile();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(pencere, "Geçerli bir ücret giriniz (ör. 229.99).");
            }
        });
        sag.add(kaydetBtn, BorderLayout.SOUTH);

        Runnable izgaraYenile = new Runnable() {
            @Override
            public void run() {
                izgara.removeAll();
                String q = arama.getText().trim().toLowerCase();
                for (Platformlar.Platform p : Platformlar.LISTE) {
                    if (!q.isEmpty() && !p.ad.toLowerCase().contains(q) && !p.kategori.toLowerCase().contains(q)) continue;
                    boolean aktif = secili[0].kod.equals(p.kod);
                    JPanel kutu = yuvarlakPanel(14, bgCard(), aktif ? ANA_RENK : borderCol());
                    kutu.setLayout(new BorderLayout(0, 4));
                    kutu.setBorder(new EmptyBorder(10, 6, 8, 6));
                    kutu.setPreferredSize(new Dimension(135, 108));
                    kutu.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
                    kutu.add(new JLabel(Platformlar.platformLogosuCiz(p.kod, 48), SwingConstants.CENTER), BorderLayout.CENTER);
                    JLabel pAd = new JLabel(p.ad, SwingConstants.CENTER);
                    pAd.setFont(new Font("SansSerif", Font.BOLD, 11));
                    pAd.setForeground(textMain());
                    kutu.add(pAd, BorderLayout.SOUTH);
                    kutu.addMouseListener(new MouseAdapter() {
                        @Override
                        public void mouseClicked(MouseEvent e) {
                            secili[0] = p;
                            ozelGorsel[0] = null;
                            onizlemeIkon.setIcon(Platformlar.platformLogosuCiz(p.kod, 56));
                            adAlani.setText("CUSTOM".equals(p.kod) ? "" : p.ad);
                            run();
                        }
                    });
                    izgara.add(kutu);
                }
                izgara.revalidate();
                izgara.repaint();
            }
        };

        arama.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { izgaraYenile.run(); }
            public void removeUpdate(DocumentEvent e) { izgaraYenile.run(); }
            public void changedUpdate(DocumentEvent e) { izgaraYenile.run(); }
        });
        izgaraYenile.run();

        kok.add(sol, BorderLayout.CENTER);
        kok.add(sag, BorderLayout.EAST);
        pencere.setContentPane(kok);
        pencere.setVisible(true);
    }


    private void detayPenceresiAc(Veritabani.Abonelik ab, String baslangicYm) {
        JDialog pencere = new JDialog(this, ab.ad + " • Ödeme Geçmişi", true);
        pencere.setSize(660, 550);
        pencere.setLocationRelativeTo(this);

        JPanel kok = new JPanel(new BorderLayout(0, 12));
        kok.setBackground(bgApp());
        kok.setBorder(new EmptyBorder(16, 20, 16, 20));

        JPanel ust = new JPanel(new BorderLayout(14, 0)) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setPaint(new GradientPaint(0, 0, new Color(49, 46, 129), getWidth(), getHeight(), new Color(124, 58, 237)));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 16, 16);
                g2.dispose();
            }
        };
        ust.setOpaque(false);
        ust.setBorder(new EmptyBorder(14, 16, 14, 16));
        ust.add(new JLabel(Platformlar.ikonGetir(ab.gorselYolu, ab.ad, 64)), BorderLayout.WEST);
        JLabel ustBilgi = new JLabel(String.format(
                "<html><b style='font-size:15px;color:white'>%s</b><br><font color='#e0e7ff'>Aylık: %.2f TL  •  Başlangıç: %s</font></html>",
                ab.ad, ab.aylikUcret, ab.baslangicTarihi));
        ust.add(ustBilgi, BorderLayout.CENTER);
        kok.add(ust, BorderLayout.NORTH);

        YearMonth basYm = YearMonth.parse(ab.baslangicTarihi.substring(0, 7));
        YearMonth simdi = YearMonth.now();
        JComboBox<Integer> yilKutu = new JComboBox<>();
        for (int y = simdi.getYear() + 1; y >= Math.min(basYm.getYear(), simdi.getYear() - 5); y--) yilKutu.addItem(y);
        YearMonth seciliYm = YearMonth.parse(baslangicYm);
        yilKutu.setSelectedItem(seciliYm.getYear());
        JComboBox<String> ayKutu = new JComboBox<>(AYLAR);
        ayKutu.setSelectedIndex(seciliYm.getMonthValue() - 1);

        JButton durumDegistirBtn = new JButton();
        durumDegistirBtn.setPreferredSize(new Dimension(220, 34));
        durumDegistirBtn.setForeground(Color.WHITE);
        durumDegistirBtn.setFont(new Font("SansSerif", Font.BOLD, 12));
        durumDegistirBtn.setFocusPainted(false);

        JPanel tarihBar = yuvarlakPanel(12, bgCard(), borderCol());
        tarihBar.setLayout(new FlowLayout(FlowLayout.LEFT, 8, 8));
        tarihBar.add(new JLabel("Dönem:"));
        tarihBar.add(yilKutu);
        tarihBar.add(ayKutu);
        tarihBar.add(durumDegistirBtn);

        DefaultTableModel model = new DefaultTableModel(new String[]{"Dönem", "Tutar", "Durum", "İşlem Tarihi"}, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable tablo = new JTable(model);
        tablo.setRowHeight(30);
        tablo.getColumnModel().getColumn(2).setCellRenderer(new DefaultTableCellRenderer() {
            public Component getTableCellRendererComponent(JTable t, Object v, boolean sel, boolean foc, int r, int c) {
                JLabel l = (JLabel) super.getTableCellRendererComponent(t, v, sel, foc, r, c);
                l.setFont(new Font("SansSerif", Font.BOLD, 12));
                if (!sel) l.setForeground(String.valueOf(v).contains("Ödendi") ? YESIL : KIRMIZI);
                return l;
            }
        });

        Runnable yenileDetay = () -> {
            String hedef = String.format("%04d-%02d", (Integer) yilKutu.getSelectedItem(), ayKutu.getSelectedIndex() + 1);
            boolean odendi = db.ayOdendiMi(ab.id, hedef);
            durumDegistirBtn.setText(odendi ? "✓ ÖDENDİ (Ödenmedi Yap)" : "Ödenmedi (Ödendi Yap)");
            durumDegistirBtn.setBackground(odendi ? YESIL : KIRMIZI);

            model.setRowCount(0);
            Map<String, Veritabani.OdemeKaydi> kayitMap = new HashMap<>();
            for (Veritabani.OdemeKaydi k : db.odemeGecmisiniGetir(ab.id)) kayitMap.put(k.yilAy, k);

            YearMonth cursor = simdi;
            YearMonth altSinir = basYm.isAfter(simdi) ? simdi : basYm;
            while (!cursor.isBefore(altSinir)) {
                String kStr = cursor.toString();
                Veritabani.OdemeKaydi r = kayitMap.get(kStr);
                model.addRow(new Object[]{
                        kStr,
                        String.format("%.2f TL", r != null ? r.tutar : ab.aylikUcret),
                        (r != null && r.odendi) ? "✓ Ödendi" : "Ödenmedi",
                        (r != null && r.odemeTarihi != null) ? r.odemeTarihi : "-"
                });
                cursor = cursor.minusMonths(1);
            }
        };

        yilKutu.addActionListener(e -> yenileDetay.run());
        ayKutu.addActionListener(e -> yenileDetay.run());
        durumDegistirBtn.addActionListener(e -> {
            String hedef = String.format("%04d-%02d", (Integer) yilKutu.getSelectedItem(), ayKutu.getSelectedIndex() + 1);
            db.odemeDurumuGuncelle(ab.id, hedef, ab.aylikUcret, !db.ayOdendiMi(ab.id, hedef));
            yenileDetay.run();
            ekraniYenile();
        });
        tablo.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2 && tablo.getSelectedRow() >= 0) {
                    String hedef = (String) model.getValueAt(tablo.getSelectedRow(), 0);
                    db.odemeDurumuGuncelle(ab.id, hedef, ab.aylikUcret, !db.ayOdendiMi(ab.id, hedef));
                    yenileDetay.run();
                    ekraniYenile();
                }
            }
        });

        JPanel orta = new JPanel(new BorderLayout(0, 10));
        orta.setOpaque(false);
        orta.add(tarihBar, BorderLayout.NORTH);
        orta.add(new JScrollPane(tablo), BorderLayout.CENTER);
        kok.add(orta, BorderLayout.CENTER);

        JPanel alt = new JPanel(new BorderLayout());
        alt.setOpaque(false);
        JButton silBtn = butonYap("Aboneliği Sil", new Color(254, 226, 226), new Color(153, 27, 27));
        silBtn.addActionListener(e -> {
            if (JOptionPane.showConfirmDialog(pencere, ab.ad + " silinsin mi?", "Onay", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
                db.abonelikSil(ab.id);
                pencere.dispose();
                ekraniYenile();
            }
        });
        JButton kapatBtn = butonYap("Kapat", ANA_RENK, Color.WHITE);
        kapatBtn.addActionListener(e -> pencere.dispose());
        alt.add(silBtn, BorderLayout.WEST);
        alt.add(kapatBtn, BorderLayout.EAST);
        kok.add(alt, BorderLayout.SOUTH);

        yenileDetay.run();
        pencere.setContentPane(kok);
        pencere.setVisible(true);
    }

    private static class HareketliBanner extends JPanel {
        private double fareX = 300, hedefX = 300;
        private double fareY = 30, hedefY = 30;

        public HareketliBanner() {
            setOpaque(false);
            addMouseMotionListener(new MouseMotionAdapter() {
                @Override
                public void mouseMoved(MouseEvent e) {
                    hedefX = e.getX();
                    hedefY = e.getY();
                }
            });
            new javax.swing.Timer(16, e -> {
                fareX += (hedefX - fareX) * 0.1;
                fareY += (hedefY - fareY) * 0.1;
                repaint();
            }).start();
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int w = getWidth(), h = getHeight();
            g2.setClip(new RoundRectangle2D.Double(0, 0, w, h, 18, 18));
            g2.setPaint(new GradientPaint(0, 0, new Color(79, 70, 229), w, h, new Color(168, 85, 247)));
            g2.fillRect(0, 0, w, h);

            RadialGradientPaint isik = new RadialGradientPaint(
                    new Point((int) fareX, (int) fareY), 220f,
                    new float[]{0f, 1f},
                    new Color[]{new Color(236, 72, 153, 130), new Color(236, 72, 153, 0)}
            );
            g2.setPaint(isik);
            g2.fillOval((int) fareX - 220, (int) fareY - 220, 440, 440);
            g2.dispose();
            super.paintComponent(g);
        }
    }

    private class KategoriDagilimPanel extends JPanel {
        private Map<String, Double> veri = new LinkedHashMap<>();
        private double toplam = 0;
        private double animOran = 1.0;
        private final javax.swing.Timer katTimer;
        private final Color[] renkler = {
                new Color(99, 102, 241), new Color(16, 185, 129), new Color(245, 158, 11),
                new Color(236, 72, 153), new Color(14, 165, 233), new Color(139, 92, 246)
        };

        public KategoriDagilimPanel() {
            setOpaque(false);
            setPreferredSize(new Dimension(0, 76));
            setMaximumSize(new Dimension(Integer.MAX_VALUE, 76));
            katTimer = new javax.swing.Timer(16, e -> {
                animOran += (1.0 - animOran) * 0.16;
                repaint();
                if (1.0 - animOran < 0.01) {
                    animOran = 1.0;
                    repaint();
                    ((javax.swing.Timer) e.getSource()).stop();
                }
            });
        }

        public void guncelle(Map<String, Double> veri, double toplam) {
            this.veri = veri;
            this.toplam = toplam;
            this.animOran = 0.05;
            katTimer.start();
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            g2.setColor(bgCard());
            g2.fill(new RoundRectangle2D.Double(0, 0, getWidth() - 1, getHeight() - 1, 14, 14));
            g2.setColor(borderCol());
            g2.draw(new RoundRectangle2D.Double(0, 0, getWidth() - 1, getHeight() - 1, 14, 14));

            g2.setColor(textMuted());
            g2.setFont(new Font("SansSerif", Font.BOLD, 11));
            g2.drawString("KATEGORİ DAĞILIMI", 16, 20);

            int barX = 16, barY = 28, barW = getWidth() - 32, barH = 12;
            if (toplam <= 0 || veri.isEmpty()) {
                g2.setColor(borderCol());
                g2.fillRoundRect(barX, barY, barW, barH, 8, 8);
                g2.setColor(textMuted());
                g2.setFont(new Font("SansSerif", Font.PLAIN, 11));
                g2.drawString("Kategori dağılımını görmek için abonelik ekleyin.", 16, 58);
                g2.dispose();
                return;
            }

            int x = barX, idx = 0, lejantX = 16;
            for (Map.Entry<String, Double> e : veri.entrySet()) {
                Color c = renkler[idx % renkler.length];
                int parcaW = (int) Math.round((e.getValue() / toplam) * barW * animOran);
                if (idx == veri.size() - 1 && animOran > 0.98) parcaW = Math.max(0, barX + barW - x);
                g2.setColor(c);
                g2.fillRoundRect(x, barY, Math.max(4, parcaW - 2), barH, 6, 6);
                x += parcaW;

                int yuzde = (int) Math.round((e.getValue() / toplam) * 100);
                String etiket = String.format("%s %%%d (%.0f₺)", e.getKey(), yuzde, e.getValue());
                g2.setColor(c);
                g2.fillOval(lejantX, 50, 8, 8);
                g2.setColor(textMain());
                g2.setFont(new Font("SansSerif", Font.PLAIN, 11));
                g2.drawString(etiket, lejantX + 12, 58);
                lejantX += g2.getFontMetrics().stringWidth(etiket) + 22;
                idx++;
            }
            g2.dispose();
        }
    }


    private static class YumusakKart extends JPanel {
        private final int r;
        private final Color seritRenk;
        private Color mevcutBg, hedefBg;
        private Color mevcutBorder, hedefBorder;
        private float golgeAlfa = 0.04f, hedefGolge = 0.04f;
        private final javax.swing.Timer timer;

        public YumusakKart(int r, Color normalBg, Color hoverBg, Color normalBorder, Color hoverBorder, Color seritRenk) {
            this.r = r;
            this.seritRenk = seritRenk;
            this.mevcutBg = this.hedefBg = normalBg;
            this.mevcutBorder = this.hedefBorder = normalBorder;
            setOpaque(false);

            timer = new javax.swing.Timer(16, e -> {
                mevcutBg = renkGecisi(mevcutBg, hedefBg, 0.15f);
                mevcutBorder = renkGecisi(mevcutBorder, hedefBorder, 0.15f);
                golgeAlfa += (hedefGolge - golgeAlfa) * 0.18f;
                repaint();
                if (mevcutBg.equals(hedefBg) && mevcutBorder.equals(hedefBorder) && Math.abs(hedefGolge - golgeAlfa) < 0.005f) {
                    ((javax.swing.Timer) e.getSource()).stop();
                }
            });

            addMouseListener(new MouseAdapter() {
                public void mouseEntered(MouseEvent e) { hedefBg = hoverBg; hedefBorder = hoverBorder; hedefGolge = 0.12f; timer.start(); }
                public void mouseExited(MouseEvent e) { hedefBg = normalBg; hedefBorder = normalBorder; hedefGolge = 0.04f; timer.start(); }
            });
        }

        private Color renkGecisi(Color c1, Color c2, float t) {
            return new Color(
                    Math.round(c1.getRed() + (c2.getRed() - c1.getRed()) * t),
                    Math.round(c1.getGreen() + (c2.getGreen() - c1.getGreen()) * t),
                    Math.round(c1.getBlue() + (c2.getBlue() - c1.getBlue()) * t)
            );
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            g2.setColor(new Color(15, 23, 42, Math.round(golgeAlfa * 255)));
            g2.fill(new RoundRectangle2D.Double(2, 4, getWidth() - 4, getHeight() - 4, r, r));

            Shape s = new RoundRectangle2D.Double(0, 0, getWidth() - 2, getHeight() - 4, r, r);
            g2.setColor(mevcutBg);
            g2.fill(s);
            g2.setColor(seritRenk);
            g2.fill(new RoundRectangle2D.Double(6, 12, 5, getHeight() - 28, 5, 5));
            g2.setColor(mevcutBorder);
            g2.draw(s);
            g2.dispose();
            super.paintComponent(g);
        }
    }


    private static class HalkaGrafik extends JPanel {
        private double mevcutYuzde = 0;
        private int hedefYuzde = 0;
        private final javax.swing.Timer animTimer;

        public HalkaGrafik() {
            setOpaque(false);
            setPreferredSize(new Dimension(120, 110));
            animTimer = new javax.swing.Timer(16, e -> {
                mevcutYuzde += (hedefYuzde - mevcutYuzde) * 0.14;
                repaint();
                if (Math.abs(hedefYuzde - mevcutYuzde) < 0.3) {
                    mevcutYuzde = hedefYuzde;
                    repaint();
                    ((javax.swing.Timer) e.getSource()).stop();
                }
            });
        }

        public void setYuzde(int yuzde) {
            this.hedefYuzde = Math.max(0, Math.min(100, yuzde));
            animTimer.start();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int size = 84, x = (getWidth() - size) / 2, y = (getHeight() - size) / 2;
            g2.setStroke(new BasicStroke(9f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            g2.setColor(new Color(255, 255, 255, 45));
            g2.drawOval(x, y, size, size);
            if (mevcutYuzde > 0.5) {
                g2.setColor(new Color(52, 211, 153));
                g2.draw(new Arc2D.Double(x, y, size, size, 90, -3.6 * mevcutYuzde, Arc2D.OPEN));
            }
            String yazi = "%" + Math.round(mevcutYuzde);
            g2.setColor(Color.WHITE);
            g2.setFont(new Font("SansSerif", Font.BOLD, 17));
            FontMetrics fm = g2.getFontMetrics();
            g2.drawString(yazi, x + (size - fm.stringWidth(yazi)) / 2, y + (size - fm.getHeight()) / 2 + fm.getAscent());
            g2.dispose();
        }
    }

    private JLabel degerEtiketi(Color renk) {
        JLabel l = new JLabel("0.00 TL");
        l.setFont(new Font("SansSerif", Font.BOLD, 19));
        l.setForeground(renk);
        return l;
    }

    private JPanel renkliOzetKarti(String baslik, JLabel deger, Color acikBg, Color acikBorder, Color vurgu) {
        JPanel kart = new JPanel(new BorderLayout(0, 6)) {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                Color bg = karanlikMod ? bgCard() : acikBg;
                Color br = karanlikMod ? vurgu.darker() : acikBorder;
                g2.setColor(bg);
                g2.fill(new RoundRectangle2D.Double(0, 0, getWidth() - 1, getHeight() - 1, 14, 14));
                g2.setColor(br);
                g2.draw(new RoundRectangle2D.Double(0, 0, getWidth() - 1, getHeight() - 1, 14, 14));
                g2.dispose();
            }
        };
        kart.setOpaque(false);
        kart.setBorder(new EmptyBorder(12, 14, 12, 14));
        JLabel b = new JLabel(baslik);
        b.setFont(new Font("SansSerif", Font.BOLD, 11));
        b.setForeground(textMuted());
        JPanel serit = new JPanel();
        serit.setPreferredSize(new Dimension(0, 3));
        serit.setBackground(vurgu);
        kart.add(b, BorderLayout.NORTH);
        kart.add(deger, BorderLayout.CENTER);
        kart.add(serit, BorderLayout.SOUTH);
        return kart;
    }

    private JButton butonYap(String metin, Color bg, Color fg) {
        JButton b = new JButton(metin);
        b.setBackground(bg);
        b.setForeground(fg);
        b.setFocusPainted(false);
        b.setFont(new Font("SansSerif", Font.BOLD, 12));
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return b;
    }

    private JPanel yuvarlakPanel(int r, Color bg, Color border) {
        JPanel p = new JPanel() {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                Shape s = new RoundRectangle2D.Double(0, 0, getWidth() - 1, getHeight() - 1, r, r);
                if (bg != null) { g2.setColor(bg); g2.fill(s); }
                if (border != null) { g2.setColor(border); g2.draw(s); }
                g2.dispose();
                super.paintComponent(g);
            }
        };
        p.setOpaque(false);
        return p;
    }
}
