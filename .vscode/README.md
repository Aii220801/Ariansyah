# 🛒 Aplikasi Kasir Toko - Java Web (No Build Tools)

Aplikasi Kasir berbasis web sederhana yang dibuat menggunakan bahasa pemrograman **Java murni (Native)** memanfaatkan `HttpServer` bawaan JDK dan terhubung langsung ke database **MySQL (XAMPP)**. Proyek ini dikembangkan menggunakan **Visual Studio Code** tanpa menggunakan *build tools* seperti Maven atau Gradle.

---

## ✨ Fitur Utama
* **Koneksi Database Real-time:** Terhubung langsung dengan MySQL di XAMPP.
* **Tampilan Web Responsive:** Menggunakan HTML5 & CSS3 dengan desain modern dan bersih.
* **Fitur CRUD (Create & Read):** * Menampilkan daftar produk (ID, Nama, Harga, Stok) langsung dari database ke tabel web.
  * Menambah produk baru ke database melalui form input di halaman web tanpa *reload* manual.
* **Ringan:** Tidak memerlukan server eksternal seperti Tomcat atau GlassFish karena menggunakan `com.sun.net.httpserver`.

---

## 🛠️ Prasyarat & Kebutuhan Sistem
Sebelum menjalankan proyek ini, pastikan perangkat Anda sudah menginstal:
1. **Java Development Kit (JDK)** versi 11 atau yang lebih baru.
2. **XAMPP** (untuk menjalankan Apache & MySQL).
3. **Visual Studio Code** dengan *extension* **Extension Pack for Java** terinstal.
4. **MySQL Connector/J** (`mysql-connector-j-8.x.x.jar`).

---

## 🗄️ Persiapan Database

1. Nyalakan **Apache** dan **MySQL** di XAMPP Control Panel.
2. Buka browser dan akses `http://localhost/phpmyadmin/`.
3. Buat database baru dengan nama **`db_toko`**.
4. Masuk ke menu **SQL** pada database tersebut, lalu jalankan perintah berikut untuk membuat tabel dan mengisi data awal:

```sql
CREATE TABLE produk (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nama_produk VARCHAR(100) NOT NULL,
    harga INT NOT NULL,
    stok INT NOT NULL
);

INSERT INTO produk (nama_produk, harga, stok) VALUES 
('Kopi Hitam', 5000, 20),
('Teh Manis', 4000, 50),
('Roti Bakar', 12000, 15);