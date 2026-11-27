# Tugas 3 - Input Data dan JTable

## Identitas

Nama: Lestari Vebrianti  
NPM: 243040044  
Mata Kuliah: Praktikum Pemrograman II

## Lingkungan Pengembangan

IDE: Visual Studio Code  
JDK: Java 23.0.2  
Compiler: javac 23.0.2  
Sistem Operasi: Windows

## Deskripsi Program

Program ini merupakan aplikasi inventaris barang menggunakan Java Swing dan JTable.

Data barang yang digunakan terdiri dari:

- Kode Barang
- Nama Barang
- Kategori
- Jumlah
- Harga
- Persediaan

Nilai persediaan dihitung dengan rumus:

Persediaan = Jumlah × Harga

## Fitur Program

Program memiliki beberapa fitur:

- Menampilkan data barang pada JTable.
- Menambahkan data barang.
- Mengubah data barang.
- Menghapus data barang dengan konfirmasi.
- Memilih baris pada JTable untuk mengisi form.
- Membersihkan form dengan tombol Bersihkan.
- Validasi kode barang kosong.
- Validasi kode barang duplikat.
- Validasi jumlah tidak boleh negatif.
- Validasi harga tidak boleh negatif.
- Validasi input angka.
- Sorting data pada JTable.

## Struktur Program

Program terdiri dari tiga class utama:

### Barang.java

Digunakan untuk menyimpan data barang seperti kode, nama, kategori, jumlah, dan harga.

### BarangTableModel.java

Digunakan sebagai TableModel untuk menghubungkan data barang dengan JTable.

### Main.java

Digunakan untuk membuat tampilan aplikasi, form input, tombol, JTable, validasi, dan proses tambah, ubah, serta hapus data.

## Data Awal

Program menyediakan 10 data barang dengan 3 kategori:

- Elektronik
- ATK
- Perlengkapan

## Cara Menjalankan Program

### 1. Compile

Buka Terminal pada folder:

PP2_243040044

Kemudian jalankan:

```text
javac -d bin Pertemuan3\Tugas3\*.java
```

### 2. Jalankan Program

```text
java -cp bin Pertemuan3.Tugas3.Main
```

## Pengujian

Pengujian dilakukan untuk memastikan fitur program dapat berjalan dengan baik, meliputi:

1. Menampilkan data awal.
2. Menambah data barang.
3. Memilih data pada JTable.
4. Mengubah data barang.
5. Menghapus data dengan konfirmasi.
6. Menolak kode barang yang duplikat.
7. Menolak kode barang yang kosong.
8. Menolak jumlah negatif.
9. Menolak harga negatif.
10. Menolak input angka yang tidak valid.
11. Menolak proses ubah jika tidak ada baris yang dipilih.
12. Menolak proses hapus jika tidak ada baris yang dipilih.
13. Menguji sorting pada JTable.
14. Menguji pemilihan baris setelah sorting.
15. Menguji tombol Bersihkan.

## Penyimpanan Data

Data barang disimpan di dalam koleksi pada memori selama program berjalan. Data tidak menggunakan database sehingga data tidak disimpan setelah aplikasi ditutup.
