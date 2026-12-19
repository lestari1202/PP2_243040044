
import java.sql.SQLException;
import java.util.List;

public class BarangService {
    private final BarangDAO dao;

    public BarangService(BarangDAO dao) {
        if (dao == null) {
            throw new IllegalArgumentException("DAO tidak boleh null.");
        }
        this.dao = dao;
    }

    public void simpan(Barang b) throws SQLException {
        dao.simpan(b);
    }

    public void ubah(String kodeLama, Barang b) throws SQLException {
        dao.ubah(kodeLama, b);
    }

    public void hapus(String kode) throws SQLException {
        dao.hapus(kode);
    }

    public Barang cariByKode(String kode) throws SQLException {
        return dao.cariByKode(kode);
    }

    public List<Barang> ambilSemua() throws SQLException {
        return dao.ambilSemua();
    }

    public List<Barang> cariDaftar(String kataKunci) throws SQLException {
        return dao.cariDaftar(kataKunci);
    }

    public List<Barang> cariBerdasarkanKategori(String kategori)
            throws SQLException {
        return dao.cariBerdasarkanKategori(kategori);
    }
}
