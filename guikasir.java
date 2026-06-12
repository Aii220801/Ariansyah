import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class guikasir extends JFrame {
    // Komponen GUI
    private JTextField txtNama, txtHarga, txtStok;
    private JButton btnTambah, btnRefresh;
    private JTable tabelProduk;
    private DefaultTableModel modelTabel;

    public guikasir() {
        // Pengaturan Window Utama
        setTitle("Aplikasi Kasir Toko - Terhubung MySQL");
        setSize(600, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // 1. PANEL INPUT (Atas)
        JPanel panelInput = new JPanel(new GridLayout(4, 2, 5, 5));
        panelInput.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        panelInput.add(new JLabel("Nama Produk:"));
        txtNama = new JTextField();
        panelInput.add(txtNama);

        panelInput.add(new JLabel("Harga (Rp):"));
        txtHarga = new JTextField();
        panelInput.add(txtHarga);

        panelInput.add(new JLabel("Stok:"));
        txtStok = new JTextField();
        panelInput.add(txtStok);

        btnTambah = new JButton("Tambah Produk");
        btnRefresh = new JButton("Refresh Tabel");
        panelInput.add(btnTambah);
        panelInput.add(btnRefresh);

        add(panelInput, BorderLayout.NORTH);

        // 2. PANEL TABEL (Tengah)
        String[] kolom = {"ID", "Nama Produk", "Harga", "Stok"};
        modelTabel = new DefaultTableModel(kolom, 0);
        tabelProduk = new JTable(modelTabel);
        JScrollPane scrollPane = new JScrollPane(tabelProduk);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));
        add(scrollPane, BorderLayout.CENTER);

        // --- LOGIKA TOMBOL & DATABASE ---

        // Load data pertama kali saat aplikasi dibuka
        tampilkanData();

        // Aksi tombol Tambah
        btnTambah.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                tambahData();
            }
        });

        // Aksi tombol Refresh
        btnRefresh.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                tampilkanData();
            }
        });
    }

    // Fungsi untuk MENAMPILKAN DATA dari MySQL ke JTable
    private void tampilkanData() {
        modelTabel.setRowCount(0); // Kosongkan tabel terlebih dahulu
        Connection conn = koneksi.getKoneksi(); // Memanggil koneksi Anda
        
        if (conn != null) {
            String query = "SELECT * FROM produk";
            try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(query)) {
                while (rs.next()) {
                    Object[] row = {
                        rs.getInt("id"),
                        rs.getString("nama_produk"),
                        rs.getInt("harga"),
                        rs.getInt("stok")
                    };
                    modelTabel.addRow(row);
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Gagal memuat data: " + e.getMessage());
            }
        }
    }

    // Fungsi untuk MENAMBAH DATA ke MySQL
    private void tambahData() {
        String nama = txtNama.getText();
        String hargaStr = txtHarga.getText();
        String stokStr = txtStok.getText();

        // Validasi input kosong
        if (nama.isEmpty() || hargaStr.isEmpty() || stokStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Semua kolom harus diisi!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Connection conn = koneksi.getKoneksi();
        if (conn != null) {
            String query = "INSERT INTO produk (nama_produk, harga, stok) VALUES (?, ?, ?)";
            try (PreparedStatement ps = conn.prepareStatement(query)) {
                ps.setString(1, nama);
                ps.setInt(2, Integer.parseInt(hargaStr));
                ps.setInt(3, Integer.parseInt(stokStr));
                
                int hasil = ps.executeUpdate();
                if (hasil > 0) {
                    JOptionPane.showMessageDialog(this, "Produk berhasil ditambahkan!");
                    tampilkanData(); // Refresh isi tabel
                    // Kosongkan form input
                    txtNama.setText("");
                    txtHarga.setText("");
                    txtStok.setText("");
                }
            } catch (NumberFormatException nfe) {
                JOptionPane.showMessageDialog(this, "Harga dan Stok harus berupa angka!", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Gagal menambah data: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}

