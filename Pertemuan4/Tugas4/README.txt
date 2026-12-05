# Aplikasi Inventaris Barang (Java Swing & JDBC)

**Tugas 4 — Persistensi Basis Data melalui JDBC**

**Mata Kuliah:** Praktikum Pemrograman II (`IF21W0508`)  
**Nama:** Lestari Vebrianti  
**NPM:** 243040044  
**Kelas:** B

---

## 1. Lingkungan Pengembangan

Aplikasi ini dikembangkan menggunakan perangkat dan teknologi berikut:

- **JDK:** Java SE Development Kit `23.0.2`
- **IDE:** Visual Studio Code dengan Extension Pack for Java
- **Build Tool:** Apache Maven
- **Database:** MySQL / MariaDB
- **Driver JDBC:** MySQL Connector/J `8.0.30`

## 2. Struktur Proyek

Struktur folder proyek aplikasi Inventaris Barang adalah sebagai berikut:

```text
Tugas4/
├── pom.xml
├── README.md
├── docs/
│   └── evidence/
│       ├── SS01_tampilan_aplikasi.png
│       ├── SS02_data_barang.png
│       ├── SS03_tambah_barang.png
│       ├── SS04_ubah_barang.png
│       ├── SS05_hapus_barang.png
│       ├── SS06_pencarian_barang.png
│       └── SS07_database_mysql.png
└── src/
    └── main/
        └── java/
            ├── Barang.java
            ├── BarangDao.java
            ├── BarangTableModel.java
            ├── DbConfig.java
            └── Main.java
```

## 3. Persiapan Basis Data

Sebelum menjalankan aplikasi, pastikan layanan MySQL sudah aktif.

Buat database dan tabel `barang` menggunakan perintah SQL berikut:

```sql
CREATE DATABASE IF NOT EXISTS inventaris_243040044;

USE inventaris_243040044;

CREATE TABLE IF NOT EXISTS barang (
    kode VARCHAR(20) PRIMARY KEY,
    nama VARCHAR(100) NOT NULL,
    kategori VARCHAR(50) NOT NULL,
    jumlah INT NOT NULL CHECK (jumlah >= 0),
    harga DOUBLE NOT NULL CHECK (harga >= 0)
);
```

Sesuaikan konfigurasi koneksi database pada file `DbConfig.java`, terutama bagian URL, USER, dan PASSWORD apabila konfigurasi MySQL lokal berbeda.

## 4. Fitur Aplikasi

Aplikasi Inventaris Barang memiliki beberapa fitur utama:

1. **Tambah Barang**  
   Menambahkan data barang baru ke dalam database.

2. **Tampilkan Barang**  
   Menampilkan seluruh data barang pada komponen JTable.

3. **Ubah Barang**  
   Memperbarui informasi barang yang sudah tersimpan.

4. **Hapus Barang**  
   Menghapus data barang dari database.

5. **Pencarian Barang**  
   Mencari barang berdasarkan kode atau nama barang.

6. **Perhitungan Nilai Persediaan**  
   Menghitung nilai persediaan berdasarkan jumlah barang dan harga satuan.

## 5. Langkah Build dan Run

### A. Menggunakan Maven melalui Terminal

1. Buka folder proyek `Tugas4` di Visual Studio Code.
2. Buka terminal melalui menu Terminal → New Terminal.
3. Pastikan terminal berada di dalam folder proyek yang memiliki file `pom.xml`.
4. Jalankan perintah berikut untuk membersihkan dan melakukan kompilasi:

```bash
mvn clean compile
```

5. Jalankan aplikasi menggunakan perintah:

```bash
mvn exec:java -Dexec.mainClass="Main"
```

Pastikan konfigurasi Maven Exec Plugin sudah tersedia pada `pom.xml`.

### B. Menggunakan Visual Studio Code

1. Buka folder `Tugas4` menggunakan Visual Studio Code.
2. Tunggu hingga Extension Pack for Java selesai memuat proyek dan dependensi Maven.
3. Buka file `src/main/java/Main.java`.
4. Klik tombol **Run** pada bagian method `main`.
5. Aplikasi akan terbuka apabila koneksi database berhasil dilakukan.

## 6. Catatan Perubahan dari Tugas 3 ke Tugas 4

Pada Tugas 4 terdapat beberapa pengembangan dari aplikasi Tugas 3, yaitu:

- **Persistensi Data:** Mengubah penyimpanan data sementara menggunakan ArrayList menjadi penyimpanan permanen pada database MySQL melalui JDBC.
- **Pemisahan Layer Akses Data:** Menambahkan kelas `DbConfig` untuk mengatur koneksi database dan `BarangDao` untuk menangani operasi CRUD.
- **Operasi Database:** Menambahkan operasi SELECT, INSERT, UPDATE, DELETE, serta pencarian berdasarkan kode atau nama barang.
- **Keamanan dan Pengelolaan Resource:** Menggunakan PreparedStatement untuk membantu mencegah SQL Injection serta try-with-resources untuk mengelola koneksi dan resource database.
- **Sinkronisasi Tampilan:** Memperbarui isi JTable berdasarkan data yang diperoleh dari database setelah operasi berhasil dilakukan.
- **Penanganan Kesalahan:** Menangani kesalahan koneksi, data duplikat, dan kegagalan operasi database agar tidak menampilkan pesan keberhasilan ketika operasi gagal.

## 7. Penutup

Aplikasi Inventaris Barang dibuat menggunakan Java Swing dan JDBC dengan MySQL sebagai media penyimpanan data permanen.

Melalui aplikasi ini, pengguna dapat melakukan pengelolaan data barang melalui fitur tambah, tampil, ubah, hapus, dan pencarian. Penggunaan JDBC dan pola DAO membantu memisahkan proses pengolahan data dari tampilan aplikasi sehingga program lebih terstruktur dan mudah dikembangkan.