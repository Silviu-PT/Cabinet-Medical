package ro.cabinet.service;

import ro.cabinet.db.UserDB;
import ro.cabinet.util.PasswordUtil;

import java.sql.SQLException;

public class AuthService {

    private final UserDB userDB = new UserDB();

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
