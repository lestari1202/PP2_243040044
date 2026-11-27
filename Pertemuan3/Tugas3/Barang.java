package Pertemuan3.Tugas3;

public class Barang {
    private String kode;
    private String nama;
    private String kategori;
    private int jumlah;
    private double harga;

    public Barang(String kode, String nama, String kategori,
                  int jumlah, double harga) {

        if (kode == null || kode.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Kode barang tidak boleh kosong.");
        }

        if (nama == null || nama.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Nama barang tidak boleh kosong.");
        }

        if (kategori == null || kategori.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Kategori barang tidak boleh kosong.");
        }

        if (jumlah < 0) {
            throw new IllegalArgumentException(
                    "Jumlah tidak boleh negatif.");
        }

        if (!Double.isFinite(harga) || harga < 0) {
            throw new IllegalArgumentException(
                    "Harga tidak boleh negatif dan harus berupa angka yang valid.");
        }

        this.kode = kode.trim();
        this.nama = nama.trim();
        this.kategori = kategori.trim();
        this.jumlah = jumlah;
        this.harga = harga;
    }

    public String getKode() {
        return kode;
    }

    public String getNama() {
        return nama;
    }

    public String getKategori() {
        return kategori;
    }

    public int getJumlah() {
        return jumlah;
    }

    public double getHarga() {
        return harga;
    }

    public double getPersediaan() {
        return jumlah * harga;
    }

    public void setNama(String nama) {
        if (nama == null || nama.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Nama barang tidak boleh kosong.");
        }

        this.nama = nama.trim();
    }

    public void setKategori(String kategori) {
        if (kategori == null || kategori.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Kategori barang tidak boleh kosong.");
        }

        this.kategori = kategori.trim();
    }

    public void setJumlah(int jumlah) {
        if (jumlah < 0) {
            throw new IllegalArgumentException(
                    "Jumlah tidak boleh negatif.");
        }

        this.jumlah = jumlah;
    }

    public void setHarga(double harga) {
        if (!Double.isFinite(harga) || harga < 0) {
            throw new IllegalArgumentException(
                    "Harga tidak boleh negatif dan harus berupa angka yang valid.");
        }

        this.harga = harga;
    }
}