package ro.cabinet.util;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/**
 * Clasa PasswordUtil contine metode utilitare pentru procesarea parolelor.
 *
 * In prezent, aceasta clasa ofera o metoda pentru calcularea
 * hash-ului unei parole folosind algoritmul SHA-256.
 */
public class PasswordUtil {

    /**
     * Calculeaza hash-ul SHA-256 pentru un text primit ca parametru.
     *
     * Textul este convertit in octeti folosind codarea UTF-8,
     * iar rezultatul este returnat sub forma unui sir hexadecimal.
     *
     * @param text textul pentru care se calculeaza hash-ul
     * @return hash-ul SHA-256 corespunzator textului
     * @throws RuntimeException daca algoritmul SHA-256 nu este disponibil
     */
    public static String sha256(String text) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] digest = md.digest(text.getBytes(StandardCharsets.UTF_8));

            StringBuilder sb = new StringBuilder();
            for (byte b : digest) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();

        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("SHA-256 nu este disponibil.", e);
        }
    }
}
