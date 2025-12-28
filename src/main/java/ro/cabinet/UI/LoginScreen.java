package ro.cabinet.UI;

import ro.cabinet.service.AuthService;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;

public class LoginScreen extends JFrame {

    private final AuthService authService = new AuthService();

    private JTextField txtUsername;
    private JPasswordField txtPassword;

    public LoginScreen() {
        setTitle("Login - Cabinet medical");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(420, 220);
        setLocationRelativeTo(null);

        initUI();
    }

    private void initUI() {
        JPanel panel = new JPanel(new GridLayout(3, 2, 8, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        txtUsername = new JTextField();
        txtPassword = new JPasswordField();

        JButton btnLogin = new JButton("Login");
        JButton btnExit = new JButton("Ieșire");

        panel.add(new JLabel("Username:"));
        panel.add(txtUsername);

        panel.add(new JLabel("Parolă:"));
        panel.add(txtPassword);

        panel.add(btnLogin);
        panel.add(btnExit);

        add(panel);

        btnExit.addActionListener(e -> System.exit(0));
        btnLogin.addActionListener(e -> onLogin());

        // Enter pe parola => login
        txtPassword.addActionListener(e -> onLogin());
    }

    private void onLogin() {
        String user = txtUsername.getText();
        String pass = new String(txtPassword.getPassword());

        try {
            boolean ok = authService.login(user, pass);
            if (ok) {
                JOptionPane.showMessageDialog(this, "Autentificare reușită!", "Info",
                        JOptionPane.INFORMATION_MESSAGE);

                // deschidem MainScreen și închidem login-ul
                MainScreen main = new MainScreen();
                main.setVisible(true);
                dispose();

            } else {
                JOptionPane.showMessageDialog(this, "Username sau parolă incorecte.", "Eroare",
                        JOptionPane.ERROR_MESSAGE);
            }

        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Eroare",
                    JOptionPane.ERROR_MESSAGE);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this,
                    "Eroare DB la login: " + ex.getMessage(),
                    "Eroare",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}
