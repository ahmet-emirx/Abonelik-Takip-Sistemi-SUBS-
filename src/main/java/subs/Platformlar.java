package subs;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.Arc2D;
import java.awt.geom.Path2D;
import java.awt.geom.RoundRectangle2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.List;

public class Platformlar {

    public static class Platform {
        public final String kod;
        public final String ad;
        public final String kategori;
        public final Color arkaPlan1;
        public final Color arkaPlan2;
        public final Color vurguRenk;

        public Platform(String kod, String ad, String kategori, Color arkaPlan1, Color arkaPlan2, Color vurguRenk) {
            this.kod = kod;
            this.ad = ad;
            this.kategori = kategori;
            this.arkaPlan1 = arkaPlan1;
            this.arkaPlan2 = arkaPlan2;
            this.vurguRenk = vurguRenk;
        }
    }

    public static final List<Platform> LISTE = List.of(

            new Platform("NETFLIX", "Netflix", "TV & Dizi", new Color(36, 36, 44), new Color(15, 15, 20), new Color(229, 9, 20)),
            new Platform("DISNEY", "Disney+", "TV & Dizi", new Color(12, 42, 138), new Color(29, 78, 216), Color.WHITE),
            new Platform("PRIME", "Amazon Prime", "TV & Dizi", new Color(15, 23, 42), new Color(30, 58, 138), new Color(0, 168, 225)),
            new Platform("BLUTV", "BluTV / Max", "TV & Dizi", new Color(0, 45, 200), new Color(37, 99, 235), Color.WHITE),
            new Platform("EXXEN", "Exxen", "TV & Dizi", new Color(253, 224, 71), new Color(234, 179, 8), new Color(15, 23, 42)),
            new Platform("GAIN", "GAİN", "TV & Dizi", new Color(244, 63, 94), new Color(190, 18, 60), Color.WHITE),
            new Platform("TOD", "TOD (beIN)", "TV & Dizi", new Color(139, 92, 246), new Color(91, 33, 182), Color.WHITE),
            new Platform("TABII", "tabii", "TV & Dizi", new Color(16, 185, 129), new Color(5, 150, 105), Color.WHITE),
            new Platform("APPLETV", "Apple TV+", "TV & Dizi", new Color(50, 50, 58), new Color(20, 20, 25), Color.WHITE),
            new Platform("TVPLUS", "TV+", "TV & Dizi", new Color(245, 158, 11), new Color(217, 119, 6), Color.WHITE),
            new Platform("MUBI", "MUBI", "TV & Dizi", new Color(30, 58, 138), new Color(17, 24, 39), Color.WHITE),
            new Platform("CRUNCHY", "Crunchyroll", "TV & Dizi", new Color(249, 115, 22), new Color(234, 88, 12), Color.WHITE),
            new Platform("PARAMOUNT", "Paramount+", "TV & Dizi", new Color(2, 132, 199), new Color(3, 105, 161), Color.WHITE),


            new Platform("SPOTIFY", "Spotify", "Müzik", new Color(28, 30, 36), new Color(14, 16, 20), new Color(30, 215, 96)),
            new Platform("YOUTUBE", "YouTube Premium", "Müzik", new Color(255, 245, 247), new Color(254, 226, 226), new Color(255, 0, 0)),
            new Platform("APPLEMUSIC", "Apple Music", "Müzik", new Color(251, 113, 133), new Color(225, 29, 72), Color.WHITE),
            new Platform("TIDAL", "TIDAL", "Müzik", new Color(30, 30, 36), new Color(10, 10, 14), Color.WHITE),
            new Platform("DEEZER", "Deezer", "Müzik", new Color(168, 85, 247), new Color(126, 34, 206), Color.WHITE),
            new Platform("FIZY", "fizy", "Müzik", new Color(250, 204, 21), new Color(202, 138, 4), new Color(15, 23, 42)),


            new Platform("PSPLUS", "PlayStation Plus", "Oyun", new Color(0, 55, 145), new Color(0, 32, 96), new Color(250, 204, 21)),
            new Platform("XBOX", "Xbox Game Pass", "Oyun", new Color(22, 163, 74), new Color(15, 100, 20), Color.WHITE),
            new Platform("NINTENDO", "Nintendo Online", "Oyun", new Color(239, 68, 68), new Color(185, 28, 28), Color.WHITE),
            new Platform("EAPLAY", "EA Play", "Oyun", new Color(30, 41, 59), new Color(15, 23, 42), new Color(244, 63, 94)),
            new Platform("GEFORCE", "GeForce NOW", "Oyun", new Color(132, 204, 22), new Color(77, 124, 15), Color.WHITE),
            new Platform("DISCORD", "Discord Nitro", "Oyun", new Color(99, 102, 241), new Color(67, 56, 202), Color.WHITE),
            new Platform("TWITCH", "Twitch", "Oyun", new Color(168, 85, 247), new Color(107, 33, 168), Color.WHITE),


            new Platform("CHATGPT", "ChatGPT Plus", "Yapay Zeka", new Color(16, 163, 127), new Color(13, 115, 90), Color.WHITE),
            new Platform("CLAUDE", "Claude Pro", "Yapay Zeka", new Color(217, 119, 6), new Color(180, 83, 9), Color.WHITE),
            new Platform("GEMINI", "Gemini Advanced", "Yapay Zeka", new Color(59, 130, 246), new Color(109, 40, 217), Color.WHITE),
            new Platform("MIDJOURNEY", "Midjourney", "Yapay Zeka", new Color(30, 41, 59), new Color(15, 23, 42), Color.WHITE),
            new Platform("COPILOT", "GitHub Copilot", "Yapay Zeka", new Color(36, 41, 47), new Color(13, 17, 23), new Color(56, 189, 248)),


            new Platform("ICLOUD", "iCloud+", "Bulut & İş", new Color(56, 189, 248), new Color(37, 99, 235), Color.WHITE),
            new Platform("GOOGLEONE", "Google One", "Bulut & İş", new Color(59, 130, 246), new Color(29, 78, 216), Color.WHITE),
            new Platform("MS365", "Microsoft 365", "Bulut & İş", new Color(234, 88, 12), new Color(194, 65, 12), Color.WHITE),
            new Platform("DROPBOX", "Dropbox", "Bulut & İş", new Color(37, 99, 235), new Color(30, 64, 175), Color.WHITE),
            new Platform("NOTION", "Notion Plus", "Bulut & İş", new Color(51, 51, 56), new Color(24, 24, 27), Color.WHITE),


            new Platform("ADOBE", "Adobe Creative", "Tasarım & Eğitim", new Color(239, 68, 68), new Color(153, 27, 27), Color.WHITE),
            new Platform("CANVA", "Canva Pro", "Tasarım & Eğitim", new Color(6, 182, 212), new Color(79, 70, 229), Color.WHITE),
            new Platform("FIGMA", "Figma Pro", "Tasarım & Eğitim", new Color(168, 85, 247), new Color(236, 72, 153), Color.WHITE),
            new Platform("DUOLINGO", "Duolingo Super", "Tasarım & Eğitim", new Color(88, 204, 2), new Color(22, 163, 74), Color.WHITE),
            new Platform("STRAVA", "Strava", "Tasarım & Eğitim", new Color(249, 115, 22), new Color(194, 65, 12), Color.WHITE),


            new Platform("CUSTOM", "Özel / Diğer", "Diğer", new Color(100, 116, 139), new Color(51, 65, 85), Color.WHITE)
    );

    public static String kategoriBul(String gorselYolu, String ad) {
        if (gorselYolu != null && gorselYolu.startsWith("BUILTIN:")) {
            String kod = gorselYolu.substring("BUILTIN:".length());
            for (Platform p : LISTE) if (p.kod.equalsIgnoreCase(kod)) return p.kategori;
        }
        if (ad != null) {
            String k = ad.toLowerCase();
            for (Platform p : LISTE) if (p.ad.toLowerCase().contains(k) || k.contains(p.ad.toLowerCase())) return p.kategori;
        }
        return "Diğer";
    }

    public static Color markaRengiBul(String gorselYolu) {
        if (gorselYolu != null && gorselYolu.startsWith("BUILTIN:")) {
            String kod = gorselYolu.substring("BUILTIN:".length());
            for (Platform p : LISTE) {
                if (p.kod.equalsIgnoreCase(kod)) {
                    return p.vurguRenk.equals(Color.WHITE) ? p.arkaPlan1 : p.vurguRenk;
                }
            }
        }
        return new Color(99, 102, 241);
    }


    public static Icon ikonGetir(String gorselYolu, String yedekAd, int boyut) {
        if (gorselYolu != null && gorselYolu.startsWith("BUILTIN:")) {
            return platformLogosuCiz(gorselYolu.substring("BUILTIN:".length()), boyut);
        }

        if (gorselYolu != null && !gorselYolu.isBlank()) {
            File dosya = new File(gorselYolu);
            if (dosya.exists() && dosya.isFile()) {
                ImageIcon ham = new ImageIcon(gorselYolu);
                if (ham.getIconWidth() > 0 && ham.getIconHeight() > 0) {
                    return new Icon() {
                        public int getIconWidth() { return boyut; }
                        public int getIconHeight() { return boyut; }
                        public void paintIcon(Component c, Graphics g, int x, int y) {
                            Graphics2D g2 = (Graphics2D) g.create();
                            kaliteAyarla(g2);
                            g2.translate(x, y);
                            int arc = Math.max(12, boyut / 3);
                            g2.setClip(new RoundRectangle2D.Double(0, 0, boyut, boyut, arc, arc));
                            g2.drawImage(ham.getImage(), 0, 0, boyut, boyut, null);
                            g2.dispose();
                        }
                    };
                }
            }
        }
        return basHarfLogosuCiz(yedekAd, boyut);
    }

    public static Icon platformLogosuCiz(String kod, int boyut) {
        Platform p = LISTE.stream().filter(x -> x.kod.equalsIgnoreCase(kod)).findFirst()
                .orElse(LISTE.get(LISTE.size() - 1));

        return new Icon() {
            @Override public int getIconWidth() { return boyut; }
            @Override public int getIconHeight() { return boyut; }

            @Override
            public void paintIcon(Component c, Graphics g, int x, int y) {
                Graphics2D g2 = (Graphics2D) g.create();
                kaliteAyarla(g2);
                g2.translate(x, y);

                int s = boyut;
                double arc = Math.max(12, s / 3.0);
                g2.setPaint(new GradientPaint(0, 0, p.arkaPlan1, s, s, p.arkaPlan2));
                g2.fill(new RoundRectangle2D.Double(0, 0, s, s, arc, arc));

                g2.setColor(new Color(255, 255, 255, 65));
                g2.setStroke(new BasicStroke(1.2f));
                g2.draw(new RoundRectangle2D.Double(0.6, 0.6, s - 1.2, s - 1.2, arc, arc));

                switch (p.kod) {
                    case "NETFLIX" -> cizNetflix(g2, s, p.vurguRenk);
                    case "SPOTIFY" -> cizSpotify(g2, s, p.vurguRenk);
                    case "YOUTUBE" -> cizYouTube(g2, s, p.vurguRenk);
                    case "DISNEY" -> cizDisney(g2, s, p.vurguRenk);
                    case "PRIME" -> cizPrime(g2, s, p.vurguRenk);
                    case "APPLEMUSIC" -> cizMuzikNotasi(g2, s, p.vurguRenk);
                    case "BLUTV" -> cizYazi(g2, s, p.vurguRenk, "Blu", 0.34f);
                    case "EXXEN" -> cizYazi(g2, s, p.vurguRenk, "EXX", 0.29f);
                    case "GAIN" -> cizYazi(g2, s, p.vurguRenk, "GAİN", 0.26f);
                    case "TOD" -> cizYazi(g2, s, p.vurguRenk, "TOD", 0.30f);
                    case "TABII" -> cizYazi(g2, s, p.vurguRenk, "tabii", 0.25f);
                    case "APPLETV" -> cizYazi(g2, s, p.vurguRenk, "tv+", 0.33f);
                    case "TVPLUS" -> cizYazi(g2, s, p.vurguRenk, "TV+", 0.32f);
                    case "MUBI" -> cizYazi(g2, s, p.vurguRenk, "MUBI", 0.24f);
                    case "CRUNCHY" -> cizYazi(g2, s, p.vurguRenk, "CR", 0.36f);
                    case "PARAMOUNT" -> cizYazi(g2, s, p.vurguRenk, "P+", 0.36f);
                    case "TIDAL" -> cizYazi(g2, s, p.vurguRenk, "TDL", 0.28f);
                    case "DEEZER" -> cizYazi(g2, s, p.vurguRenk, "dzr", 0.30f);
                    case "FIZY" -> cizYazi(g2, s, p.vurguRenk, "fizy", 0.28f);
                    case "PSPLUS" -> cizYazi(g2, s, p.vurguRenk, "PS+", 0.31f);
                    case "XBOX" -> cizYazi(g2, s, p.vurguRenk, "GP", 0.35f);
                    case "NINTENDO" -> cizYazi(g2, s, p.vurguRenk, "NSO", 0.27f);
                    case "EAPLAY" -> cizYazi(g2, s, p.vurguRenk, "EA", 0.36f);
                    case "GEFORCE" -> cizYazi(g2, s, p.vurguRenk, "GFN", 0.27f);
                    case "DISCORD" -> cizYazi(g2, s, p.vurguRenk, "DC", 0.35f);
                    case "TWITCH" -> cizYazi(g2, s, p.vurguRenk, "Tw", 0.36f);
                    case "CHATGPT" -> cizYazi(g2, s, p.vurguRenk, "GPT", 0.28f);
                    case "CLAUDE" -> cizYazi(g2, s, p.vurguRenk, "AI", 0.36f);
                    case "GEMINI" -> cizYazi(g2, s, p.vurguRenk, "✦", 0.48f);
                    case "MIDJOURNEY" -> cizYazi(g2, s, p.vurguRenk, "MJ", 0.35f);
                    case "COPILOT" -> cizYazi(g2, s, p.vurguRenk, "</>", 0.30f);
                    case "ICLOUD" -> cizYazi(g2, s, p.vurguRenk, "iC+", 0.31f);
                    case "GOOGLEONE" -> cizYazi(g2, s, p.vurguRenk, "G1", 0.35f);
                    case "MS365" -> cizYazi(g2, s, p.vurguRenk, "365", 0.29f);
                    case "DROPBOX" -> cizYazi(g2, s, p.vurguRenk, "DB", 0.35f);
                    case "NOTION" -> cizYazi(g2, s, p.vurguRenk, "N", 0.45f);
                    case "ADOBE" -> cizYazi(g2, s, p.vurguRenk, "Ai", 0.38f);
                    case "CANVA" -> cizYazi(g2, s, p.vurguRenk, "C", 0.45f);
                    case "FIGMA" -> cizYazi(g2, s, p.vurguRenk, "Fg", 0.36f);
                    case "DUOLINGO" -> cizYazi(g2, s, p.vurguRenk, "Duo", 0.29f);
                    case "STRAVA" -> cizYazi(g2, s, p.vurguRenk, "ST", 0.36f);
                    default -> cizYazi(g2, s, p.vurguRenk, "+", 0.52f);
                }
                g2.dispose();
            }
        };
    }

    private static Icon basHarfLogosuCiz(String ad, int boyut) {
        return new Icon() {
            public int getIconWidth() { return boyut; }
            public int getIconHeight() { return boyut; }
            public void paintIcon(Component c, Graphics g, int x, int y) {
                Graphics2D g2 = (Graphics2D) g.create();
                kaliteAyarla(g2);
                g2.translate(x, y);
                g2.setPaint(new GradientPaint(0, 0, new Color(99, 102, 241), boyut, boyut, new Color(168, 85, 247)));
                g2.fill(new RoundRectangle2D.Double(0, 0, boyut, boyut, boyut / 3.0, boyut / 3.0));
                String harf = (ad != null && !ad.isBlank()) ? ad.trim().substring(0, 1).toUpperCase() : "?";
                cizYazi(g2, boyut, Color.WHITE, harf, 0.46f);
                g2.dispose();
            }
        };
    }

    private static void kaliteAyarla(Graphics2D g2) {
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
        g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
        g2.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE);
    }

    private static void cizNetflix(Graphics2D g2, int s, Color kirmizi) {
        double px = s * 0.27, py = s * 0.18, w = s * 0.13, h = s - 2 * py;
        g2.setColor(new Color(165, 7, 15));
        g2.fill(new RoundRectangle2D.Double(px, py, w, h, 2, 2));
        g2.fill(new RoundRectangle2D.Double(s - px - w, py, w, h, 2, 2));
        g2.setColor(kirmizi);
        Path2D serit = new Path2D.Double();
        serit.moveTo(px, py);
        serit.lineTo(px + w, py);
        serit.lineTo(s - px, py + h);
        serit.lineTo(s - px - w, py + h);
        serit.closePath();
        g2.fill(serit);
    }

    private static void cizSpotify(Graphics2D g2, int s, Color yesil) {
        g2.setColor(yesil);
        double m = s * 0.15;
        g2.fill(new java.awt.geom.Ellipse2D.Double(m, m, s - 2 * m, s - 2 * m));
        g2.setColor(new Color(16, 18, 22));
        g2.setStroke(new BasicStroke(Math.max(1.8f, s * 0.068f), BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g2.draw(new Arc2D.Double(s * 0.27, s * 0.33, s * 0.46, s * 0.24, 25, 130, Arc2D.OPEN));
        g2.draw(new Arc2D.Double(s * 0.30, s * 0.46, s * 0.40, s * 0.20, 25, 130, Arc2D.OPEN));
        g2.draw(new Arc2D.Double(s * 0.34, s * 0.59, s * 0.32, s * 0.15, 25, 130, Arc2D.OPEN));
    }

    private static void cizYouTube(Graphics2D g2, int s, Color kirmizi) {
        g2.setColor(kirmizi);
        double rw = s * 0.72, rh = s * 0.50;
        g2.fill(new RoundRectangle2D.Double((s - rw) / 2.0, (s - rh) / 2.0, rw, rh, s * 0.18, s * 0.18));
        g2.setColor(Color.WHITE);
        Path2D ucgen = new Path2D.Double();
        ucgen.moveTo(s * 0.43, s * 0.36);
        ucgen.lineTo(s * 0.64, s * 0.50);
        ucgen.lineTo(s * 0.43, s * 0.64);
        ucgen.closePath();
        g2.fill(ucgen);
    }

    private static void cizDisney(Graphics2D g2, int s, Color beyaz) {
        g2.setColor(new Color(147, 197, 253));
        g2.setStroke(new BasicStroke(Math.max(1.5f, s * 0.045f), BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g2.draw(new Arc2D.Double(s * 0.18, s * 0.20, s * 0.64, s * 0.34, 15, 150, Arc2D.OPEN));
        cizYazi(g2, s, beyaz, "D+", 0.38f);
    }

    private static void cizPrime(Graphics2D g2, int s, Color mavi) {
        cizYazi(g2, s, Color.WHITE, "prime", 0.23f);
        g2.setColor(mavi);
        g2.setStroke(new BasicStroke(Math.max(1.5f, s * 0.055f), BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g2.draw(new Arc2D.Double(s * 0.24, s * 0.56, s * 0.52, s * 0.20, 200, 140, Arc2D.OPEN));
    }

    private static void cizMuzikNotasi(Graphics2D g2, int s, Color beyaz) {
        g2.setColor(beyaz);
        g2.setStroke(new BasicStroke(Math.max(1.8f, s * 0.075f), BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g2.fill(new java.awt.geom.Ellipse2D.Double(s * 0.25, s * 0.58, s * 0.19, s * 0.15));
        g2.fill(new java.awt.geom.Ellipse2D.Double(s * 0.54, s * 0.52, s * 0.19, s * 0.15));
        g2.draw(new java.awt.geom.Line2D.Double(s * 0.42, s * 0.64, s * 0.42, s * 0.27));
        g2.draw(new java.awt.geom.Line2D.Double(s * 0.71, s * 0.58, s * 0.71, s * 0.21));
        g2.draw(new java.awt.geom.Line2D.Double(s * 0.42, s * 0.27, s * 0.71, s * 0.21));
    }

    private static void cizYazi(Graphics2D g2, int s, Color renk, String metin, float oran) {
        g2.setColor(renk);
        g2.setFont(new Font("SansSerif", Font.BOLD, Math.max(10, Math.round(s * oran))));
        FontMetrics fm = g2.getFontMetrics();
        int x = (s - fm.stringWidth(metin)) / 2;
        int y = (s - fm.getHeight()) / 2 + fm.getAscent();
        g2.drawString(metin, x, y);
    }
}
