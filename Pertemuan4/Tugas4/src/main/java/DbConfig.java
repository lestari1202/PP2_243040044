
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConfig {

    private static final String URL =
        "jdbc:mysql://localhost:3306/inventaris_243040044?useSSL=false&serverTimezone=Asia/Jakarta";

    private static final String USER = "root";
    private static final String PASSWORD = "";

    public static Connection bukaKoneksi() throws SQLException {
        return DriverManager.getConnection(
            URL, USER, PASSWORD
        );
    }

    public static void tesKoneksi() {
        try (Connection conn = bukaKoneksi()) {
            if (conn.isValid(5)) {
                System.out.println("Koneksi database berhasil!");
            }
        } catch (SQLException e) {
            System.out.println("Koneksi gagal: " + e.getMessage());
        }
    }
}
