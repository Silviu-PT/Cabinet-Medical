package ro.cabinet.db;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Clasa {@code UserDB} gestionează operațiile de acces la baza de date
 * pentru entitatea utilizator.
 *
 * Această clasă oferă metode pentru verificarea existenței unui utilizator
 * în tabelul USERS, pe baza numelui de utilizator și a parolei criptate.
 */
public class UserDB {

    /**
     * Verifică dacă există un utilizator în baza de date cu
     * username-ul și parola specificate.
     *
     * Metoda execută o interogare SQL de tip {@code SELECT COUNT(*)}
     * asupra tabelului USERS, folosind un {@link PreparedStatement}
     * pentru a preveni atacurile de tip SQL Injection.
     *
     * @param username numele de utilizator care trebuie verificat
     * @param passwordHash parola utilizatorului, sub formă de hash
     * @return {@code true} dacă există cel puțin un utilizator cu datele date,
     *         {@code false} în caz contrar
     * @throws SQLException dacă apare o eroare la accesarea bazei de date
     */
    public boolean existsUser(String username, String passwordHash) throws SQLException {
        String sql = "SELECT COUNT(*) FROM USERS WHERE USERNAME = ? AND PASSWORD_HASH = ?";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, passwordHash);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
                return false;
            }
        }
    }
}

