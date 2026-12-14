package subs;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.sql.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Veritabani {

    private static final String DB_URL = "jdbc:sqlite:subs_abonelik.db";
    private static final DateTimeFormatter TARIH_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");


    public static class Kullanici {
        public final int id;
        public final String kullaniciAdi;

        public Kullanici(int id, String kullaniciAdi) {
            this.id = id;
            this.kullaniciAdi = kullaniciAdi;
        }
    }

    public static class Abonelik {
        public final int id;
        public final String ad;
        public final double aylikUcret;
        public final String gorselYolu;
        public final String baslangicTarihi;
        public final int faturaGunu;

        public Abonelik(int id, String ad, double aylikUcret, String gorselYolu, String baslangicTarihi, int faturaGunu) {
            this.id = id;
            this.ad = ad;
            this.aylikUcret = aylikUcret;
            this.gorselYolu = gorselYolu;
            this.baslangicTarihi = baslangicTarihi;
            this.faturaGunu = faturaGunu;
        }
    }

    public static class OdemeKaydi {
        public final String yilAy;
        public final double tutar;
        public final boolean odendi;
        public final String odemeTarihi;

        public OdemeKaydi(String yilAy, double tutar, boolean odendi, String odemeTarihi) {
            this.yilAy = yilAy;
            this.tutar = tutar;
            this.odendi = odendi;
            this.odemeTarihi = odemeTarihi;
        }
    }

    public static class AylikOzet {
        public final double toplamTutar;
        public final double odenenTutar;
        public final double kalanTutar;
        public final int toplamSayi;
        public final int odenenSayi;

        public AylikOzet(double toplamTutar, double odenenTutar, double kalanTutar, int toplamSayi, int odenenSayi) {
            this.toplamTutar = toplamTutar;
            this.odenenTutar = odenenTutar;
            this.kalanTutar = kalanTutar;
            this.toplamSayi = toplamSayi;
            this.odenenSayi = odenenSayi;
        }
    }

    private Connection baglan() throws SQLException {
        Connection conn = DriverManager.getConnection(DB_URL);
        try (Statement stmt = conn.createStatement()) {
            stmt.execute("PRAGMA foreign_keys = ON;");
        }
        return conn;
    }


    public void tablolariOlustur() {
        String sqlKullanicilar = """
                CREATE TABLE IF NOT EXISTS users (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    username TEXT NOT NULL UNIQUE,
                    password_hash TEXT NOT NULL
                );
                """;

        String sqlAbonelikler = """
                CREATE TABLE IF NOT EXISTS subscriptions (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    user_id INTEGER NOT NULL,
                    app_name TEXT NOT NULL,
                    monthly_fee REAL NOT NULL,
                    image_path TEXT,
                    start_date TEXT NOT NULL,
                    billing_day INTEGER NOT NULL DEFAULT 1,
                    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
                );
                """;

        String sqlOdemeler = """
                CREATE TABLE IF NOT EXISTS payment_history (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    subscription_id INTEGER NOT NULL,
                    year_month TEXT NOT NULL,
                    amount REAL NOT NULL,
                    is_paid INTEGER NOT NULL DEFAULT 0,
                    paid_date TEXT,
                    UNIQUE (subscription_id, year_month),
                    FOREIGN KEY (subscription_id) REFERENCES subscriptions(id) ON DELETE CASCADE
                );
                """;

        try (Connection conn = baglan(); Statement stmt = conn.createStatement()) {
            stmt.execute(sqlKullanicilar);
            stmt.execute(sqlAbonelikler);
            stmt.execute(sqlOdemeler);
        } catch (SQLException e) {
            throw new RuntimeException("Veritabanı hatası: " + e.getMessage(), e);
        }
    }


    public static String sifrele(String parola) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] bytes = md.digest(parola.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (byte b : bytes) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public boolean kayitOl(String kullaniciAdi, String parola) {
        String sql = "INSERT INTO users (username, password_hash) VALUES (?, ?)";
        try (Connection conn = baglan(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, kullaniciAdi.trim());
            ps.setString(2, sifrele(parola));
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            return false;
        }
    }

    public Kullanici girisYap(String kullaniciAdi, String parola) {
        String sql = "SELECT id, username FROM users WHERE username = ? AND password_hash = ?";
        try (Connection conn = baglan(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, kullaniciAdi.trim());
            ps.setString(2, sifrele(parola));
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Kullanici(rs.getInt("id"), rs.getString("username"));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return null;
    }

    public void abonelikEkle(int userId, String ad, double ucret, String gorselYolu, String baslangicTarihi, int gun) {
        String sql = """
                INSERT INTO subscriptions (user_id, app_name, monthly_fee, image_path, start_date, billing_day)
                VALUES (?, ?, ?, ?, ?, ?)
                """;
        try (Connection conn = baglan(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ps.setString(2, ad.trim());
            ps.setDouble(3, ucret);
            ps.setString(4, gorselYolu);
            ps.setString(5, baslangicTarihi);
            ps.setInt(6, gun);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Abonelik> abonelikleriGetir(int userId) {
        String sql = """
                SELECT id, app_name, monthly_fee, image_path, start_date, billing_day
                FROM subscriptions
                WHERE user_id = ?
                ORDER BY app_name COLLATE NOCASE ASC
                """;
        List<Abonelik> liste = new ArrayList<>();
        try (Connection conn = baglan(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    liste.add(new Abonelik(
                            rs.getInt("id"),
                            rs.getString("app_name"),
                            rs.getDouble("monthly_fee"),
                            rs.getString("image_path"),
                            rs.getString("start_date"),
                            rs.getInt("billing_day")
                    ));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return liste;
    }

    public void abonelikSil(int abonelikId) {
        String sql = "DELETE FROM subscriptions WHERE id = ?";
        try (Connection conn = baglan(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, abonelikId);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean ayOdendiMi(int abonelikId, String yilAy) {
        String sql = "SELECT is_paid FROM payment_history WHERE subscription_id = ? AND year_month = ?";
        try (Connection conn = baglan(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, abonelikId);
            ps.setString(2, yilAy);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("is_paid") == 1;
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return false;
    }

    public void odemeDurumuGuncelle(int abonelikId, String yilAy, double tutar, boolean odendi) {
        String sql = """
                INSERT INTO payment_history (subscription_id, year_month, amount, is_paid, paid_date)
                VALUES (?, ?, ?, ?, ?)
                ON CONFLICT(subscription_id, year_month) DO UPDATE SET
                    amount = excluded.amount,
                    is_paid = excluded.is_paid,
                    paid_date = excluded.paid_date
                """;
        String tarih = odendi ? LocalDateTime.now().format(TARIH_FORMAT) : null;
        try (Connection conn = baglan(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, abonelikId);
            ps.setString(2, yilAy);
            ps.setDouble(3, tutar);
            ps.setInt(4, odendi ? 1 : 0);
            if (tarih != null) ps.setString(5, tarih);
            else ps.setNull(5, Types.VARCHAR);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<OdemeKaydi> odemeGecmisiniGetir(int abonelikId) {
        String sql = """
                SELECT year_month, amount, is_paid, paid_date
                FROM payment_history
                WHERE subscription_id = ?
                ORDER BY year_month DESC
                """;
        List<OdemeKaydi> liste = new ArrayList<>();
        try (Connection conn = baglan(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, abonelikId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    liste.add(new OdemeKaydi(
                            rs.getString("year_month"),
                            rs.getDouble("amount"),
                            rs.getInt("is_paid") == 1,
                            rs.getString("paid_date")
                    ));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return liste;
    }

    public AylikOzet aylikOzetHesapla(int userId, String yilAy) {
        String sql = """
                SELECT
                    COUNT(s.id) AS toplam_sayi,
                    COALESCE(SUM(s.monthly_fee), 0) AS toplam_tutar,
                    COALESCE(SUM(CASE WHEN ph.is_paid = 1 THEN COALESCE(ph.amount, s.monthly_fee) ELSE 0 END), 0) AS odenen_tutar,
                    COALESCE(SUM(CASE WHEN ph.is_paid = 1 THEN 1 ELSE 0 END), 0) AS odenen_sayi
                FROM subscriptions s
                LEFT JOIN payment_history ph
                    ON s.id = ph.subscription_id AND ph.year_month = ?
                WHERE s.user_id = ?
                """;
        try (Connection conn = baglan(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, yilAy);
            ps.setInt(2, userId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    double toplam = rs.getDouble("toplam_tutar");
                    double odenen = rs.getDouble("odenen_tutar");
                    return new AylikOzet(toplam, odenen, Math.max(0, toplam - odenen),
                            rs.getInt("toplam_sayi"), rs.getInt("odenen_sayi"));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return new AylikOzet(0, 0, 0, 0, 0);
    }
}
