
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class koneksi {
    // Sesuaikan "db_toko" dengan nama database Anda di XAMPP
    private static final String URL = "jdbc:mysql://localhost:3306/kasir";
    private static final String USER = "root";       // Default XAMPP
    private static final String PASSWORD = "";   // Default XAMPP (kosong)

    public static Connection getKoneksi() {
        Connection conn = null;
        try {
            // Registrasi Driver MySQL
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // Menggandeng koneksi
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            System.err.println("Error: Driver MySQL tidak ditemukan! Periksa Referenced Libraries.");
        } catch (SQLException e) {
            System.err.println("Error: Gagal terhubung ke database! Pastikan XAMPP (MySQL) sudah AKTIF.");
            System.err.println("Pesan Error: " + e.getMessage());
        }
        return conn;
    }
}
    

