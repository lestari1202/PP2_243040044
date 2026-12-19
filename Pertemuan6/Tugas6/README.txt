# Aplikasi Inventaris Barang (Java Swing, JDBC, dan DAO)

**Tugas 6 — Fitur Cetak Laporan Inventaris Barang**

**Mata Kuliah:** Praktikum Pemrograman II (IF21W0508)  
**Nama:** Lestari Vebrianti  
**NPM:** 243040044  
**Kelas:** B

---

## 1. Lingkungan Pengembangan

- JDK: Java SE Development Kit 23.0.2
- IDE: Visual Studio Code
- Build Tool: Apache Maven 3.10.3
- Database: MySQL / MariaDB
- Driver: MySQL Connector/J

## 2. Struktur Proyek

```text
Tugas6/
├── pom.xml
├── README.txt
├── docs/
│   └── bukti/
└── src/
    └── main/
        └── java/
            ├── Barang.java
            ├── BarangDAO.java
            ├── BarangService.java
            ├── BarangTableModel.java
            ├── DaoMemoryTest.java
            ├── DbConfig.java
            ├── JdbcBarangDAO.java
            ├── LaporanBarang.java
            ├── Main.java
            └── MemoryBarangDAO.java
```

## 3. Persiapan Database

Pastikan MySQL atau MariaDB sudah aktif.

Database yang digunakan:

`inventaris_243040044`

Tabel utama:

`barang`

Kolom tabel:
- kode
- nama
- kategori
- jumlah
- harga

Pastikan konfigurasi koneksi database pada aplikasi sudah sesuai dengan MySQL lokal.

Aplikasi menggunakan konfigurasi koneksi melalui `DbConfig.java` dan variabel lingkungan:
- `PP2_DB_URL`
- `PP2_DB_USER`
- `PP2_DB_PASSWORD`

## 4. Fitur Aplikasi

1. **Tambah Barang**  
   Menambahkan barang baru ke database.

2. **Tampilkan Barang**  
   Menampilkan seluruh data barang dalam JTable.

3. **Ubah Barang**  
   Memperbarui data barang yang sudah tersimpan.

4. **Hapus Barang**  
   Menghapus data barang.

5. **Pencarian Barang**  
   Mencari barang berdasarkan kode atau nama.

6. **Pengelolaan Kategori**  
   Menampilkan barang berdasarkan kategori.

7. **Perhitungan Nilai Persediaan**  
   Menghitung nilai persediaan dari jumlah dikalikan harga satuan.

8. **Laporan Inventaris**  
   Menampilkan laporan seluruh kategori atau kategori tertentu.

9. **Pratinjau Laporan**  
   Menampilkan laporan sebelum dicetak.

10. **Cetak Laporan**  
    Mencetak laporan melalui dialog printer.

11. **Laporan Multi-Halaman**  
    Mendukung laporan lebih dari satu halaman, pengulangan header tabel, dan nomor halaman.

12. **Total Nilai Persediaan**  
    Menghitung total nilai persediaan berdasarkan data yang ditampilkan.

## 5. Build dan Menjalankan Aplikasi

Buka terminal pada folder proyek yang memiliki `pom.xml`.

Jalankan kompilasi:

```bash
mvn clean compile
```

Jalankan aplikasi dengan database:

```bash
mvn exec:java "-Dexec.mainClass=Main"
```

Untuk menjalankan aplikasi menggunakan penyimpanan memory:

```bash
mvn exec:java "-Dexec.mainClass=Main" "-Dapp.dao=memory"
```

Mode memory digunakan untuk pengujian tanpa mengubah data pada database MySQL.

## 6. Pengujian

Pengujian fitur laporan meliputi:

- Laporan seluruh kategori.
- Laporan berdasarkan kategori Elektronik.
- Laporan berdasarkan kategori Aksesoris.
- Kondisi data kosong.
- Laporan dengan lebih dari 60 data barang.
- Pengulangan header pada halaman berikutnya.
- Penomoran halaman.
- Perhitungan total nilai persediaan.
- Perubahan data barang dan pembaruan hasil laporan.
- Pembatalan proses cetak.

## 7. Penutup

Aplikasi Inventaris Barang dikembangkan menggunakan Java Swing, JDBC, dan pola DAO. Pada Tugas 6, aplikasi dikembangkan dengan fitur laporan inventaris, pratinjau laporan, dan pencetakan laporan multi-halaman.

Dengan pengembangan ini, pengguna dapat melihat informasi persediaan barang secara lebih terstruktur serta mencetak laporan berdasarkan kategori maupun seluruh data barang.
