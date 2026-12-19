
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class DbConfig {

    private DbConfig() {
    }

    private static String wajibEnv(String nama) {
        String nilai = System.getenv(nama);

        if (nilai == null) {
            throw new IllegalStateException(
                    "Environment variable belum diatur: " + nama);
        }

        return nilai;
    }

    public static Connection bukaKoneksi() throws SQLException {

        String url = wajibEnv("PP2_DB_URL");
        String user = wajibEnv("PP2_DB_USER");

        // Password boleh kosong untuk MySQL Laragon.
        String password = System.getenv("PP2_DB_PASSWORD");

        if (password == null) {
            password = "";
        }

        if (url.isBlank() || user.isBlank()) {
            throw new IllegalStateException(
                    "URL dan user database tidak boleh kosong.");
        }

        return DriverManager.getConnection(url, user, password);
    }
}
