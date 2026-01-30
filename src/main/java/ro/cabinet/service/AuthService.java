package ro.cabinet.service;

import ro.cabinet.db.UserDB;
import ro.cabinet.util.PasswordUtil;

import java.sql.SQLException;

/**
 * Clasa {@code AuthService} gestionează logica de autentificare
 * a utilizatorilor în aplicație.
 *
 * Această clasă validează datele introduse de utilizator,
 * realizează criptarea parolei și apelează stratul de acces
 * la baza de date pentru verificarea existenței utilizatorului.
 */
public class AuthService {

    /**
     * Obiect utilizat pentru accesul la datele utilizatorilor
     * din baza de date.
     */
    private final UserDB userDB = new UserDB();

    /**
     * Realizează autentificarea unui utilizator pe baza
     * numelui de utilizator și a parolei în clar.
     *
     * Metoda verifică validitatea parametrilor primiți,
     * aplică funcția de hash asupra parolei și delegă
     * verificarea către clasa {@link UserDB}.
     *
     * @param username numele de utilizator introdus
     * @param plainPassword parola introdusă în format necriptat
     * @return {@code true} dacă autentificarea este reușită,
     *         {@code false} dacă datele sunt incorecte
     * @throws IllegalArgumentException dacă username-ul sau parola sunt nule sau goale
     * @throws SQLException dacă apare o eroare la accesarea bazei de date
     */
    public boolean login(String username, String plainPassword) throws SQLException {
        if (username == null || username.isBlank()) {
            throw new IllegalArgumentException("Username-ul nu poate fi gol.");
        }
        if (plainPassword == null || plainPassword.isBlank()) {
            throw new IllegalArgumentException("Parola nu poate fi goală.");
        }

        String hash = PasswordUtil.sha256(plainPassword);
        return userDB.existsUser(username.trim(), hash);
    }
}
