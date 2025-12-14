package ro.cabinet.db;
import ro.cabinet.config.Config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Clasă utilitară pentru gestionarea conexiunii la baza de date.
 * <p>
 * Această clasă este responsabilă de încărcarea driverului JDBC
 * și de furnizarea unei conexiuni către baza de date, folosind
 * parametrii definiți în fișierul de configurare.
 * </p>
 */
public class DbConnection {
    /**
     * URL-ul bazei de date.
     */
    private static final String URL = Config.get("db.url");

    /**
     * Utilizatorul bazei de date.
     */
    private static final String USER = Config.get("db.user");

    /**
     * Parola bazei de date.
     */
    private static final String PASSWORD = Config.get("db.password");

    /**
     * Bloc static pentru încărcarea driverului Oracle JDBC.
     * <p>
     * Driverul este încărcat o singură dată la inițializarea clasei.
     * </p>
     */
    static {
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    /**
     * Creează și returnează o conexiune către baza de date.
     *
     * @return conexiunea la baza de date
     * @throws SQLException dacă apare o eroare la stabilirea conexiunii
     */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}

