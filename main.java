import java.sql.Connection;

public class main {
    public static void main(String[] args) {
        System.out.println("Memeriksa koneksi database sebelum membuka GUI...");
        
        // Test koneksi terlebih dahulu
        Connection cekKoneksi = koneksi.getKoneksi();

        if (cekKoneksi != null) {
            System.out.println("Koneksi aman! Membuka Aplikasi Kasir...");
            
            // Menjalankan GUI di thread yang aman (Event Dispatch Thread)
            javax.swing.SwingUtilities.invokeLater(new Runnable() {
                public void run() {
                    guikasir aplikasi = new guikasir();
                    aplikasi.setVisible(true); // Memunculkan window kasir
                }
            });
        } else {
            System.out.println("Gagal membuka aplikasi karena database tidak terhubung.");
        }
    }
}