
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class JdbcBarangDAO implements BarangDAO {

    private Barang baca(ResultSet rs) throws SQLException {
        return new Barang(
            rs.getString("kode"),
            rs.getString("nama"),
            rs.getString("kategori"),
            rs.getInt("jumlah"),
            rs.getDouble("harga")
        );
    }

    @Override
    public void simpan(Barang b) throws SQLException {
        String sql = "INSERT INTO barang (kode,nama,kategori,jumlah,harga) VALUES (?,?,?,?,?)";

        try (Connection c = DbConfig.bukaKoneksi();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, b.getKode());
            ps.setString(2, b.getNama());
            ps.setString(3, b.getKategori());
            ps.setInt(4, b.getJumlah());
            ps.setDouble(5, b.getHarga());

            if (ps.executeUpdate() != 1) {
                throw new SQLException("Data barang tidak berhasil disimpan.");
            }
        }
    }

    @Override
    public void ubah(String kodeLama, Barang b) throws SQLException {
        String sql = "UPDATE barang SET kode=?,nama=?,kategori=?,jumlah=?,harga=? WHERE kode=?";

        try (Connection c = DbConfig.bukaKoneksi();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, b.getKode());
            ps.setString(2, b.getNama());
            ps.setString(3, b.getKategori());
            ps.setInt(4, b.getJumlah());
            ps.setDouble(5, b.getHarga());
            ps.setString(6, kodeLama);

            if (ps.executeUpdate() != 1) {
                throw new SQLException("Data barang tidak ditemukan atau gagal diubah.");
            }
        }
    }

    @Override
    public void hapus(String kode) throws SQLException {
        String sql = "DELETE FROM barang WHERE kode=?";

        try (Connection c = DbConfig.bukaKoneksi();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, kode);

            if (ps.executeUpdate() != 1) {
                throw new SQLException("Data barang tidak ditemukan.");
            }
        }
    }

    @Override
    public Barang cariByKode(String kode) throws SQLException {
        String sql = "SELECT kode,nama,kategori,jumlah,harga FROM barang WHERE kode=?";

        try (Connection c = DbConfig.bukaKoneksi();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, kode);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? baca(rs) : null;
            }
        }
    }

    @Override
    public List<Barang> ambilSemua() throws SQLException {
        return cariDaftar("");
    }

    @Override
    public List<Barang> cariDaftar(String kataKunci) throws SQLException {
        String k = kataKunci == null ? "" : kataKunci.trim();

        String sql = "SELECT kode,nama,kategori,jumlah,harga FROM barang "
                   + "WHERE (?='' OR kode LIKE ? OR nama LIKE ?) ORDER BY kode";

        List<Barang> hasil = new ArrayList<>();

        try (Connection c = DbConfig.bukaKoneksi();
             PreparedStatement ps = c.prepareStatement(sql)) {

            String pola = "%" + k + "%";
            ps.setString(1, k);
            ps.setString(2, pola);
            ps.setString(3, pola);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    hasil.add(baca(rs));
                }
            }
        }

        return hasil;
    }

    @Override
    public List<Barang> cariBerdasarkanKategori(String kategori)
            throws SQLException {

        List<Barang> hasil = new ArrayList<>();
        String k = kategori == null ? "" : kategori.trim();

        String sql;

        if (k.isEmpty() || k.equalsIgnoreCase("Semua Kategori")) {
            sql = "SELECT kode,nama,kategori,jumlah,harga FROM barang ORDER BY kode";
        } else {
            sql = "SELECT kode,nama,kategori,jumlah,harga FROM barang WHERE kategori = ? ORDER BY kode";
        }

        try (Connection c = DbConfig.bukaKoneksi();
             PreparedStatement ps = c.prepareStatement(sql)) {

            if (!k.isEmpty() && !k.equalsIgnoreCase("Semua Kategori")) {
                ps.setString(1, k);
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    hasil.add(baca(rs));
                }
            }
        }

        return hasil;
    }
}
