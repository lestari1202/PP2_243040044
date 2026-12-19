
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class MemoryBarangDAO implements BarangDAO {
    private final List<Barang> data = new ArrayList<>();

    private Barang salin(Barang b) {
        return new Barang(
            b.getKode(), b.getNama(), b.getKategori(),
            b.getJumlah(), b.getHarga()
        );
    }

    private int indexKode(String kode) {
        for (int i = 0; i < data.size(); i++) {
            if (data.get(i).getKode().equalsIgnoreCase(kode)) {
                return i;
            }
        }
        return -1;
    }

    @Override
    public void simpan(Barang b) throws SQLException {
        if (b == null) {
            throw new IllegalArgumentException("Barang tidak boleh null.");
        }
        if (indexKode(b.getKode()) >= 0) {
            throw new SQLException("Kode barang sudah digunakan.");
        }
        data.add(salin(b));
    }

    @Override
    public void ubah(String kodeLama, Barang baru) throws SQLException {
        int i = indexKode(kodeLama);
        if (i < 0) {
            throw new SQLException("Data barang tidak ditemukan.");
        }

        int j = indexKode(baru.getKode());
        if (j >= 0 && j != i) {
            throw new SQLException("Kode barang sudah digunakan.");
        }

        data.set(i, salin(baru));
    }

    @Override
    public void hapus(String kode) throws SQLException {
        int i = indexKode(kode);
        if (i < 0) {
            throw new SQLException("Data barang tidak ditemukan.");
        }
        data.remove(i);
    }

    @Override
    public Barang cariByKode(String kode) {
        int i = indexKode(kode);
        return i < 0 ? null : salin(data.get(i));
    }

    @Override
    public List<Barang> ambilSemua() {
        return cariDaftar("");
    }

    @Override
    public List<Barang> cariDaftar(String kataKunci) {
        String k = kataKunci == null ? "" : kataKunci.trim().toLowerCase();
        List<Barang> hasil = new ArrayList<>();

        for (Barang b : data) {
            if (k.isEmpty()
                    || b.getKode().toLowerCase().contains(k)
                    || b.getNama().toLowerCase().contains(k)) {
                hasil.add(salin(b));
            }
        }

        hasil.sort(Comparator.comparing(
            Barang::getKode, String.CASE_INSENSITIVE_ORDER
        ));
        return hasil;
    }

    @Override
    public List<Barang> cariBerdasarkanKategori(String kategori) {
        String k = kategori == null ? "" : kategori.trim();
        List<Barang> hasil = new ArrayList<>();

        for (Barang b : data) {
            if (k.isEmpty() || k.equalsIgnoreCase("Semua Kategori")
                    || b.getKategori().equalsIgnoreCase(k)) {
                hasil.add(salin(b));
            }
        }

        hasil.sort(Comparator.comparing(
            Barang::getKode, String.CASE_INSENSITIVE_ORDER
        ));
        return hasil;
    }
}
