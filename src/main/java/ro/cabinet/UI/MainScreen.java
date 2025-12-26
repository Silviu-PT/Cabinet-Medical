package ro.cabinet.UI;

import javax.swing.*;
import java.awt.*;

public class MainScreen extends JFrame {

    public MainScreen() {
        setTitle("Cabinet medical - Sistem de gestionare");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);

        JTabbedPane tabbedPane = new JTabbedPane();

        tabbedPane.addTab("Pacienți", new PatientPanel());
        tabbedPane.addTab("Programări / Vizite", new SchedulePanel());

        add(tabbedPane, BorderLayout.CENTER);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MainScreen screen = new MainScreen();
            screen.setVisible(true);
        });
    }
}
