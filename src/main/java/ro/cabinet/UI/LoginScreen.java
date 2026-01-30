package ro.cabinet.UI;

import ro.cabinet.service.AuthService;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;

/**
 * Clasa LoginScreen reprezinta fereastra de autentificare a aplicatiei.
 *
 * Aceasta clasa construieste interfata grafica pentru introducerea
 * username-ului si parolei si permite autentificarea utilizatorului.
 */
public class LoginScreen extends JFrame {

    /**
     * Serviciu folosit pentru autentificarea utilizatorilor.
     */
    private final AuthService authService = new AuthService();

    /**
     * Camp pentru introducerea numelui de utilizator.
     */
    private JTextField txtUsername;

    /**
     * Camp pentru introducerea parolei.
     */
    private JPasswordField txtPassword;

    /**
     * Constructorul clasei LoginScreen.
     *
     * Initializeaza fereastra si apeleaza metoda de creare a interfetei.
     */
    public LoginScreen() {
        setTitle("Login - Cabinet medical");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(420, 220);
        setLocationRelativeTo(null);

        initUI();
    }

    /**
     * Creeaza si initializeaza componentele grafice ale ferestrei.
     */
    private void initUI() {
        JPanel panel = new JPanel(new GridLayout(3, 2, 8, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        txtUsername = new JTextField();
        txtPassword = new JPasswordField();

        JButton btnLogin = new JButton("Login");
        JButton btnExit = new JButton("Iesire");

        panel.add(new JLabel("Username:"));
        panel.add(txtUsername);

        panel.add(new JLabel("Parola:"));
        panel.add(txtPassword);

        panel.add(btnLogin);
        panel.add(btnExit);

        add(panel);

        btnExit.addActionListener(e -> System.exit(0));
        btnLogin.addActionListener(e -> onLogin());

        // Apasarea tastei Enter pe campul parolei declanseaza login-ul
        txtPassword.addActionListener(e -> onLogin());
    }

    /**
     * Gestioneaza procesul de autentificare.
     *
     * Preia datele introduse de utilizator si apeleaza serviciul
     * de autentificare. Afiseaza mesaje corespunzatoare in functie
     * de rezultat.
     */
    private void onLogin() {
        String user = txtUsername.getText();
        String pass = new String(txtPassword.getPassword());

        try {
            boolean ok = authService.login(user, pass);
            if (ok) {
                JOptionPane.showMessageDialog(this,
                        "Autentificare reusita!",
                        "Info",
                        JOptionPane.INFORMATION_MESSAGE);

                // deschidem MainScreen si inchidem login-ul
                MainScreen main = new MainScreen();
                main.setVisible(true);
                dispose();

            } else {
                JOptionPane.showMessageDialog(this,
                        "Username sau parola incorecte.",
                        "Eroare",
                        JOptionPane.ERROR_MESSAGE);
            }

        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this,
                    ex.getMessage(),
                    "Eroare",
                    JOptionPane.ERROR_MESSAGE);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this,
                    "Eroare DB la login: " + ex.getMessage(),
                    "Eroare",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}
