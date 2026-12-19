
import java.sql.SQLException;
import java.util.List;

public interface BarangDAO {
    void simpan(Barang barang) throws SQLException;

    void ubah(String kodeLama, Barang barangBaru) throws SQLException;

    void hapus(String kode) throws SQLException;

    Barang cariByKode(String kode) throws SQLException;

    List<Barang> ambilSemua() throws SQLException;

    List<Barang> cariDaftar(String kataKunci) throws SQLException;

    List<Barang> cariBerdasarkanKategori(String kategori) throws SQLException;
}
