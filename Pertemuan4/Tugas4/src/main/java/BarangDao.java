

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BarangDao {

    public List<Barang> muatSemua() throws SQLException {
        String sql = "SELECT kode, nama, kategori, jumlah, harga FROM barang ORDER BY kode";
        List<Barang> hasil = new ArrayList<>();

        try (Connection conn = DbConfig.bukaKoneksi();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                hasil.add(new Barang(
                        rs.getString("kode"),
                        rs.getString("nama"),
                        rs.getString("kategori"),
                        rs.getInt("jumlah"),
                        rs.getDouble("harga")
                ));
            }
        }
        return hasil;
    }

    public List<Barang> cariByKodeAtauNama(String kataKunci) throws SQLException {
        String bersih = (kataKunci == null) ? "" : kataKunci.trim();
        if (bersih.isEmpty()) {
            return muatSemua();
        }

        String sql = "SELECT kode, nama, kategori, jumlah, harga FROM barang "
                   + "WHERE kode LIKE ? OR nama LIKE ? ORDER BY kode";
        String pola = "%" + bersih + "%";
        List<Barang> hasil = new ArrayList<>();

        try (Connection conn = DbConfig.bukaKoneksi();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, pola);
            ps.setString(2, pola);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    hasil.add(new Barang(
                            rs.getString("kode"),
                            rs.getString("nama"),
                            rs.getString("kategori"),
                            rs.getInt("jumlah"),
                            rs.getDouble("harga")
                    ));
                }
            }
        }
        return hasil;
    }

    public void tambah(Barang barang) throws SQLException {
        String sql = "INSERT INTO barang (kode, nama, kategori, jumlah, harga) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DbConfig.bukaKoneksi();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, barang.getKode());
            ps.setString(2, barang.getNama());
            ps.setString(3, barang.getKategori());
            ps.setInt(4, barang.getJumlah());
            ps.setDouble(5, barang.getHarga());

            if (ps.executeUpdate() == 0) {
                throw new SQLException("Data barang gagal disimpan.");
            }
        }
    }

    public void ubah(String kodeLama, Barang barangBaru) throws SQLException {
        String sql = "UPDATE barang SET kode = ?, nama = ?, kategori = ?, jumlah = ?, harga = ? WHERE kode = ?";

        try (Connection conn = DbConfig.bukaKoneksi();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, barangBaru.getKode());
            ps.setString(2, barangBaru.getNama());
            ps.setString(3, barangBaru.getKategori());
            ps.setInt(4, barangBaru.getJumlah());
            ps.setDouble(5, barangBaru.getHarga());
            ps.setString(6, kodeLama);

            if (ps.executeUpdate() == 0) {
                throw new SQLException("Data barang gagal diubah.");
            }
        }
    }

    public void hapus(String kode) throws SQLException {
        String sql = "DELETE FROM barang WHERE kode = ?";

        try (Connection conn = DbConfig.bukaKoneksi();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, kode);

            if (ps.executeUpdate() == 0) {
                throw new SQLException("Data barang gagal dihapus.");
            }
        }
    }
}