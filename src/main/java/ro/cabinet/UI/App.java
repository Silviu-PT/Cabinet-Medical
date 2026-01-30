package ro.cabinet.UI;

import javax.swing.SwingUtilities;

/**
 * Clasa {@code App} reprezintă punctul de intrare al aplicației.
 *
 * Aceasta inițializează interfața grafică și pornește
 * ecranul de autentificare al aplicației, folosind
 * firul de execuție dedicat Swing (Event Dispatch Thread).
 */
public class App {

    /**
     * Metoda principală a aplicației.
     *
     * Creează și afișează fereastra de login într-un mod
     * sigur pentru aplicațiile Swing, utilizând
     * {@link SwingUtilities#invokeLater(Runnable)}.
     *
     * @param args argumente transmise din linia de comandă
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            LoginScreen login = new LoginScreen();
            login.setVisible(true);
        });
    }
}
