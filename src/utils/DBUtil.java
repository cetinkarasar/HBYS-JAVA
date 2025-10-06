package utils;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import jdk.jfr.Experimental;
import model.*;

public class DBUtil {
    private static final String URL = "jdbc:sqlite:C:/Users/Çetin/Desktop/HBYS-JavaFX/hbys.db";



    public static Connection connect() {
        Connection conn = null;
        try {
            conn = DriverManager.getConnection(URL);
            if (conn != null) {
               // System.out.println("✅ Veritabanına bağlandı!");
            }
        } catch (SQLException e) {
            System.out.println("❌ Bağlantı hatası: " + e.getMessage());
        }
        return conn;
    }

    public static void createTables() {
        String createHastalar = "CREATE TABLE IF NOT EXISTS hastalar (" +
                "hasta_id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "ad TEXT NOT NULL," +
                "soyad TEXT NOT NULL," +
                "tc_no TEXT UNIQUE NOT NULL," +
                "dogum_tarihi TEXT," +
                "cinsiyet TEXT" +
                ");";

        String createDoktorlar = "CREATE TABLE IF NOT EXISTS doktorlar (" +
                "doktor_id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "ad TEXT NOT NULL," +
                "soyad TEXT NOT NULL," +
                "brans TEXT," +
                " UNIQUE(ad, soyad)" +
                ");";

        String createRandevular = "CREATE TABLE IF NOT EXISTS randevular (" +
                "randevu_id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "hasta_id INTEGER," +
                "doktor_id INTEGER," +
                "tarih TEXT," +
                "saat TEXT," +
                "FOREIGN KEY(hasta_id) REFERENCES hastalar(hasta_id)," +
                "FOREIGN KEY(doktor_id) REFERENCES doktorlar(doktor_id)," +
                "UNIQUE(hasta_id, doktor_id, tarih)" +
                ");";

        try (Connection conn = connect(); Statement stmt = conn.createStatement()) {
            stmt.execute(createHastalar);
            stmt.execute(createDoktorlar);
            stmt.execute(createRandevular);
            System.out.println("✅ Tablolar oluşturuldu!");
        } catch (SQLException e) {
            System.out.println("❌ Tablo oluşturma hatası: " + e.getMessage());
        }
    }

    public static void insertHasta(String ad, String soyad, String tcNo, String dogumTah, String cinsiyet){
        String sql = "INSERT INTO hastalar(ad, soyad, tc_no, dogum_tarihi, cinsiyet) VALUES(?,?,?,?,?)";

        try(Connection conn= connect();
            java.sql.PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, ad);
            pstmt.setString(2, soyad);
            pstmt.setString(3,tcNo);
            pstmt.setString(4,dogumTah);
            pstmt.setString(5, cinsiyet);

            pstmt.executeUpdate();
            System.out.println("Hasta eklendi " + ad + " "+ soyad);
        }
        catch (Exception e){
            System.out.println("Hasta ekleme hatası" + e.getMessage());

        }
   }
   public static void insertDoktor(String ad, String soyad, String brans) {
        String sql = "INSERT INTO doktorlar(ad, soyad, brans) VALUES(?,?,?)";
        try(Connection conn = connect();
            java.sql.PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, ad);
            pstmt.setString(2, soyad);
            pstmt.setString(3, brans);
            pstmt.executeUpdate();
            System.out.println("Doktor eklendi " + ad + " " +  soyad);
        } catch (Exception e) {
            System.out.println("Doktor ekleme hatası" + e.getMessage());
        }

   }

    public static void insertRandevu(int hastaId, int doktorId, String tarih, String saat) throws SQLException {
        String sql = "INSERT INTO randevular(hasta_id, doktor_id, tarih, saat) VALUES (?, ?, ?, ?)";
        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, hastaId);
            pstmt.setInt(2, doktorId);
            pstmt.setString(3, tarih);
            pstmt.setString(4, saat);
            pstmt.executeUpdate();
            System.out.println("✅ Randevu kaydedildi!");
        } catch (SQLException e) {
            if (e.getMessage().contains("UNIQUE")){
               throw new SQLException("Zaten bu hekimimizden bir randevunuz var");
            }
            else {
                throw  e;

            }
        }
    }
    public static List<HastaModel> getAllHastalar() {
        List<HastaModel> hastalar = new ArrayList<>();
        String sql = "SELECT hasta_id, ad, soyad, tc_no FROM hastalar";

        try (Connection conn = connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                hastalar.add(new HastaModel(
                        rs.getInt("hasta_id"),
                        rs.getString("ad"),
                        rs.getString("soyad"),
                        rs.getString("tc_no")
                ));
            }

        } catch (Exception e) {
            System.out.println("❌ Hasta listeleme hatası: " + e.getMessage());
        }
        return hastalar;
    }


    public static List<DoktorModel> getAllDoktorlar() {
        List<DoktorModel> doktorlar = new ArrayList<>();
        String sql = "SELECT doktor_id, ad, soyad, brans FROM doktorlar";

        try (Connection conn = connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                doktorlar.add(new DoktorModel(
                        rs.getInt("doktor_id"),
                        rs.getString("ad"),
                        rs.getString("soyad"),
                        rs.getString("brans")
                ));
            }

        } catch (Exception e) {
            System.out.println("❌ Doktor listeleme hatası: " + e.getMessage());
        }
        return doktorlar;
    }




    public static ObservableList<RandevuModel> getRandevularList() {
        ObservableList<RandevuModel> list = FXCollections.observableArrayList();
        String sql = "SELECT r.randevu_id, " +
                "h.ad || ' ' || h.soyad AS hasta, " +
                "d.ad || ' ' || d.soyad AS doktor, " +
                "r.tarih, r.saat " +
                "FROM randevular r " +
                "JOIN hastalar h ON r.hasta_id = h.hasta_id " +
                "JOIN doktorlar d ON r.doktor_id = d.doktor_id";

        try (Connection conn = connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new RandevuModel(
                        rs.getInt("randevu_id"),
                        rs.getString("hasta"),
                        rs.getString("doktor"),
                        rs.getString("tarih"),
                        rs.getString("saat")
                ));
            }

        } catch (Exception e) {
            System.out.println("❌ Randevu listeleme hatası: " + e.getMessage());
        }
        return list;
    }

    public static boolean isRandevuDolu(int doktorId, String tarih, String saat){
        String sql = "SELECT COUNT(*) FROM randevular WHERE doktor_id = ? AND tarih = ? AND saat = ?";
        try (Connection conn = connect();
            PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1,doktorId);
            pstmt.setString(2,tarih);
            pstmt.setString(3, saat);

            ResultSet rs = pstmt.executeQuery();
            if (rs.next()){
                return rs.getInt(1) > 0; //1 veya daha fazlaysa  dolur
            }
        } catch (Exception e){
            System.out.println("Randevu kontrol hatası: " + e.getMessage());

        }
        return false;
    }

    public static void deleteRandevu(int randevuId){
        String sql = "DELETE FROM randevular WHERE randevu_id = ?";
        try(Connection conn = connect();
            PreparedStatement pstmt = conn.prepareStatement(sql)){
            pstmt.setInt(1, randevuId);
            int etkilenen = pstmt.executeUpdate();
            if (etkilenen > 0){
                System.out.println("Randevu Silindi!");
            } else {
                System.out.println("Silinecek randevu kalmadı.");
            }
        }
        catch (Exception e){
            System.out.println("Randevu silme hatası:" + e.getMessage());
        }
    }

    public static  List<RandevuModel> getDoktorProgrami(int doktorId, String tarih) {

        List<RandevuModel> program = new ArrayList<>();

        String sql = "SELECT r.randevu_id, " +
                "h.ad || ' ' || h.soyad AS hasta, " +
                "d.ad || ' ' || d.soyad AS doktor, " +
                "r.tarih, r.saat " +
                "FROM randevular r " +
                "JOIN hastalar h ON r.hasta_id = h.hasta_id " +
                "JOIN doktorlar d ON r.doktor_id = d.doktor_id " +
                "WHERE r.doktor_id = ? AND r.tarih = ? " +
                "ORDER BY r.saat";

        try(Connection conn = connect();
        PreparedStatement pstmt = conn.prepareStatement(sql)){
            pstmt.setInt(1, doktorId);
            pstmt.setString(2, tarih);

            ResultSet rs = pstmt.executeQuery();
            while (rs.next()){
                program.add(new RandevuModel(
                        rs.getInt("randevu_id"),
                        rs.getString("hasta"),
                        rs.getString("doktor"),
                        rs.getString("tarih"),
                        rs.getString("saat")
                ));

            }
        }
        catch (Exception e){
            System.out.println("Doktor program hatası" + e.getMessage());
        }
        return program;
    }
    //Tüm ilaçları Listeleme
    public static List<IlacModel> getAllIlaclar(){
        List<IlacModel> ilaclar = new ArrayList<>();
        String sql = "SELECT * FROM ilaclar";
        try(Connection conn = connect();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()){
                ilaclar.add(new IlacModel(
                        rs.getInt("ilac_id"),
                        rs.getString("ad"),
                        rs.getString("etken_madde"),
                        rs.getString("firma")
                ));
            }
        }
        catch (Exception e){
            System.out.println("İlaç Listeleme Hatası" + e.getMessage());
        }
        return ilaclar;
    }
    //Reçete Ekleme(hasta+doktor için)
    public static int insertRecete(int hastaId, int doktorId){
        String kod ="RC" + System.currentTimeMillis(); // benxersiz
        String sql = "INSERT INTO receteler (hasta_id, doktor_id, kod) VALUES (?, ?, ?)";

        try(Connection conn = connect();
            PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            pstmt.setInt(1, hastaId);
            pstmt.setInt(2, doktorId);
            pstmt.setString(3, kod);
            pstmt.executeUpdate();

            ResultSet rs = pstmt.getGeneratedKeys();
            if (rs.next()){
                int receteId = rs.getInt(1);
                System.out.println("Reçete eklendi. Kod:" + kod);
                return receteId;
            }
        } catch (Exception e){
            System.out.println("Reçete ekleme hatası:" + e.getMessage());
        }
        return -1;
    }
    public static void insertReceteDetay(int receteId, int ilacId){
        String sql = "INSERT INTO recete_detay (recete_id, ilac_id) VALUES (?, ?)";

        try (Connection conn = connect();
            PreparedStatement pstmt = conn.prepareStatement(sql)){

            pstmt.setInt(1, receteId);
            pstmt.setInt(2, ilacId);
            pstmt.executeUpdate();
            System.out.println("Reçeteye ilaç eklendi. ID:" + ilacId);
        } catch (Exception e){
            System.out.println("Reçete detay ekleme hatası:" + e.getMessage());
        }
    }

    //Reçeteyi kod ile sorgulama
    public static List<String> getReceteByKod(String kod){
        List<String> sonuc = new ArrayList<>();
        String sql = "SELECT h.ad || ' ' || h.soyad AS hasta, i.ad AS ilac " +
                        "FROM receteler r " +
                        "JOIN hastalar h ON r.hasta_id = h.hasta_id " +
                        "JOIN recete_detay rd ON r.recete_id = rd.recete_id " +
                        "JOIN ilaclar i ON rd.ilac_id = i.ilac_id " +
                        "WHERE r.kod = ?";

        try(Connection conn = connect();
        PreparedStatement pstmt = conn.prepareStatement(sql)){
            pstmt.setString(1, kod);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()){
                String hasta = rs.getString("hasta");
                String ilac = rs.getString("ilac");
                sonuc.add(hasta + " → " + ilac);
            }
        } catch (Exception e){
            System.out.println("Reçete sorgulama hatası" + e.getMessage());
        }
        return sonuc;
    }
    public static boolean receteSil(String kod){
        String sil = "DELETE FROM receteler WHERE kod = ?";
        try(Connection conn = connect();
        PreparedStatement pstmt = conn.prepareStatement(sil)) {
            pstmt.setString(1, kod);
            int recete = pstmt.executeUpdate();

            if (recete > 0){
                System.out.println("Reçete silindii:" + kod);
                return true;
            } else {
                System.out.println("Reçete bulunamadı:" + kod);
                return false;
            }
        } catch (Exception e){
            System.out.println("Reçete silme hatası" + e.getMessage());
            return false;
        }



    }
    public static List<DoktorIstatistikModel> getDoktorIstatistikleri(){
        List<DoktorIstatistikModel> list = new ArrayList<>();
        String sql = "SELECT d.ad, d.soyad, COUNT(r.recete_id) AS receteSayisi " +
                     "FROM doktorlar d " +
                     "LEFT JOIN receteler r ON d.doktor_id = r.doktor_id " +
                     "GROUP BY d.doktor_id";
        try(Connection conn = connect();
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()){
                list.add(new DoktorIstatistikModel(
                        rs.getString("ad"),
                        rs.getString("soyad"),
                        rs.getInt("receteSayisi")
                ));
            }

        }
        catch (Exception e){
            System.out.println( "Doktor istatistikleri hatası" + e.getMessage());
        }
        return list;
    }





}
