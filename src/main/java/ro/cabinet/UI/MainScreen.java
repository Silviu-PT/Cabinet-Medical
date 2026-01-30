package ro.cabinet.UI;

import javax.swing.*;
import java.awt.*;

/**
 * Clasa MainScreen reprezinta fereastra principala a aplicatiei.
 *
 * Aceasta fereastra este afisata dupa autentificarea reusita
 * si contine interfata principala de lucru a sistemului
 * de gestionare al cabinetului medical.
 */
public class MainScreen extends JFrame {

    /**
     * Constructorul clasei MainScreen.
     *
     * Initializeaza fereastra principala si creeaza
     * tab-urile pentru gestionarea pacientilor
     * si a programarilor.
     */
    public MainScreen() {
        setTitle("Cabinet medical - Sistem de gestionare");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);

        JTabbedPane tabbedPane = new JTabbedPane();

        tabbedPane.addTab("Pacienti", new PatientPanel());
        tabbedPane.addTab("Programari / Vizite", new SchedulePanel());

        add(tabbedPane, BorderLayout.CENTER);
    }
}
