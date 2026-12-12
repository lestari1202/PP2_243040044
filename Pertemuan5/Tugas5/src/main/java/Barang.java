
public class Barang {
    private String kode;
    private String nama;
    private String kategori;
    private int jumlah;
    private double harga;

    public Barang(String kode, String nama, String kategori, int jumlah, double harga) {
        setKode(kode);
        setNama(nama);
        setKategori(kategori);
        setJumlah(jumlah);
        setHarga(harga);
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

    public void setKode(String kode) {
        if (kode == null || kode.trim().isEmpty()) {
            throw new IllegalArgumentException("Kode barang tidak boleh kosong.");
        }
        this.kode = kode.trim();
    }

    public void setNama(String nama) {
        if (nama == null || nama.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama barang tidak boleh kosong.");
        }
        this.nama = nama.trim();
    }

    public void setKategori(String kategori) {
        if (kategori == null || kategori.trim().isEmpty()) {
            throw new IllegalArgumentException("Kategori barang tidak boleh kosong.");
        }
        this.kategori = kategori.trim();
    }

    public void setJumlah(int jumlah) {
        if (jumlah < 0) {
            throw new IllegalArgumentException("Jumlah tidak boleh negatif.");
        }
        this.jumlah = jumlah;
    }

    public void setHarga(double harga) {
        if (!Double.isFinite(harga) || harga < 0) {
            throw new IllegalArgumentException("Harga tidak boleh negatif dan harus angka valid.");
        }
        this.harga = harga;
    }
}
