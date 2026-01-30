package ro.cabinet.UI;

import ro.cabinet.model.Appointment;
import ro.cabinet.model.Patient;
import ro.cabinet.model.Visit;
import ro.cabinet.service.PatientService;
import ro.cabinet.service.ScheduleService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;

/**
 * Clasa SchedulePanel reprezinta panoul pentru gestionarea programarilor si a vizitelor.
 *
 * Panoul permite:
 * - selectarea unui pacient dintr-un combo box
 * - afisarea programarilor viitoare intr-un tabel
 * - afisarea istoricului de vizite pentru pacientul selectat
 * - adaugarea unei programari noi
 * - adaugarea unei vizite noi
 */
public class SchedulePanel extends JPanel {

    /**
     * Serviciu folosit pentru operatii legate de programari si vizite.
     */
    private final ScheduleService scheduleService = new ScheduleService();

    /**
     * Serviciu folosit pentru incarcarea pacientilor.
     */
    private final PatientService patientService = new PatientService();

    /**
     * Combo box pentru selectarea pacientului.
     */
    private JComboBox<Patient> cmbPatient;

    /**
     * Tabel pentru programari (appointments) si modelul asociat.
     */
    private JTable tblAppointments;
    private DefaultTableModel appointmentModel;

    /**
     * Tabel pentru vizite (istoric) si modelul asociat.
     */
    private JTable tblVisits;
    private DefaultTableModel visitsModel;

    /**
     * Campuri pentru formularul de adaugare programare.
     */
    private JTextField txtApptDateTime;
    private JTextField txtApptReason;
    private JComboBox<String> cmbApptStatus;

    /**
     * Campuri pentru formularul de adaugare vizita.
     */
    private JTextField txtVisitDateTime;
    private JTextField txtVisitDiagnosis;
    private JTextField txtVisitNotes;

    /**
     * Formatter pentru conversia textului in LocalDateTime.
     * Format acceptat: yyyy-MM-dd HH:mm
     */
    private final DateTimeFormatter DATE_TIME_FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    /**
     * Constructorul clasei SchedulePanel.
     *
     * Initializeaza layout-ul, componentele grafice si incarca datele initiale:
     * - pacientii in combo box
     * - programarile viitoare in tabel
     */
    public SchedulePanel() {
        setLayout(new BorderLayout());
        initComponents();
        loadPatientsIntoCombo();
        loadUpcomingAppointments();
    }

    /**
     * Creeaza si initializeaza componentele grafice ale panoului.
     *
     * Structureaza interfata astfel:
     * - NORD: selectare pacient si butoane
     * - CENTRU: doua tabele (programari sus, vizite jos)
     * - SUD: formulare pentru adaugare programare si adaugare vizita
     */
    private void initComponents() {
        JPanel northPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));

        cmbPatient = new JComboBox<>();
        JButton btnReloadPatients = new JButton("Reincarca pacienti");
        JButton btnLoadVisits = new JButton("Incarca vizitele pacientului");

        northPanel.add(new JLabel("Pacient:"));
        northPanel.add(cmbPatient);
        northPanel.add(btnReloadPatients);
        northPanel.add(btnLoadVisits);

        add(northPanel, BorderLayout.NORTH);

        appointmentModel = new DefaultTableModel(
                new Object[]{"ID", "Patient ID", "Data/Ora", "Motiv", "Status"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tblAppointments = new JTable(appointmentModel);

        visitsModel = new DefaultTableModel(
                new Object[]{"ID", "Data/Ora", "Diagnostic", "Note"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tblVisits = new JTable(visitsModel);

        JSplitPane splitPane = new JSplitPane(
                JSplitPane.VERTICAL_SPLIT,
                new JScrollPane(tblAppointments),
                new JScrollPane(tblVisits)
        );
        splitPane.setResizeWeight(0.5);

        add(splitPane, BorderLayout.CENTER);

        JPanel southPanel = new JPanel(new GridLayout(2, 1));

        JPanel apptPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));

        txtApptDateTime = new JTextField(14);
        txtApptReason = new JTextField(15);
        cmbApptStatus = new JComboBox<>(new String[]{"PROGRAMAT", "ANULAT"});

        JButton btnAddAppointment = new JButton("Adauga programare");

        apptPanel.setBorder(BorderFactory.createTitledBorder("Programare noua"));
        apptPanel.add(new JLabel("Data/Ora (yyyy-MM-dd HH:mm):"));
        apptPanel.add(txtApptDateTime);
        apptPanel.add(new JLabel("Motiv:"));
        apptPanel.add(txtApptReason);
        apptPanel.add(new JLabel("Status:"));
        apptPanel.add(cmbApptStatus);
        apptPanel.add(btnAddAppointment);

        JPanel visitPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));

        txtVisitDateTime = new JTextField(14);
        txtVisitDiagnosis = new JTextField(15);
        txtVisitNotes = new JTextField(20);

        JButton btnAddVisit = new JButton("Adauga vizita");

        visitPanel.setBorder(BorderFactory.createTitledBorder("Vizita noua (istoric)"));
        visitPanel.add(new JLabel("Data/Ora (yyyy-MM-dd HH:mm):"));
        visitPanel.add(txtVisitDateTime);
        visitPanel.add(new JLabel("Diagnostic:"));
        visitPanel.add(txtVisitDiagnosis);
        visitPanel.add(new JLabel("Note:"));
        visitPanel.add(txtVisitNotes);
        visitPanel.add(btnAddVisit);

        southPanel.add(apptPanel);
        southPanel.add(visitPanel);

        add(southPanel, BorderLayout.SOUTH);

        btnLoadVisits.addActionListener(e -> {
            Patient selectedBefore = getSelectedPatient();
            loadPatientsIntoCombo();
            if (selectedBefore != null) {
                selectPatientById(selectedBefore.getId());
            }
            loadVisitsForSelectedPatient();
        });

        btnAddAppointment.addActionListener(e -> onAddAppointment());
        btnAddVisit.addActionListener(e -> onAddVisit());

        tblVisits.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                if (e.getClickCount() == 2) {
                    int row = tblVisits.getSelectedRow();
                    if (row != -1) {
                        String note = (String) visitsModel.getValueAt(row, 3);

                        JTextArea textArea = new JTextArea(note, 10, 40);
                        textArea.setLineWrap(true);
                        textArea.setWrapStyleWord(true);
                        textArea.setEditable(false);

                        JScrollPane scrollPane = new JScrollPane(textArea);

                        JOptionPane.showMessageDialog(
                                SchedulePanel.this,
                                scrollPane,
                                "Note complete",
                                JOptionPane.INFORMATION_MESSAGE
                        );
                    }
                }
            }
        });
    }

    /**
     * Incarca pacientii din baza de date si ii adauga in combo box.
     */
    private void loadPatientsIntoCombo() {
        cmbPatient.removeAllItems();
        try {
            List<Patient> patients = patientService.getAllPatients();
            for (Patient p : patients) {
                cmbPatient.addItem(p);
            }
        } catch (SQLException e) {
            showError("Eroare la incarcarea pacientilor pentru combo: " + e.getMessage());
        }
    }

    /**
     * Returneaza pacientul selectat din combo box.
     *
     * @return pacientul selectat sau null daca nu exista selectie
     */
    private Patient getSelectedPatient() {
        Object selected = cmbPatient.getSelectedItem();
        if (selected instanceof Patient) {
            return (Patient) selected;
        }
        return null;
    }

    /**
     * Selecteaza un pacient in combo box dupa ID.
     *
     * @param id id-ul pacientului care trebuie selectat
     */
    private void selectPatientById(int id) {
        for (int i = 0; i < cmbPatient.getItemCount(); i++) {
            Patient p = cmbPatient.getItemAt(i);
            if (p.getId() == id) {
                cmbPatient.setSelectedIndex(i);
                return;
            }
        }
    }

    /**
     * Incarca programarile viitoare si le afiseaza in tabel.
     */
    private void loadUpcomingAppointments() {
        try {
            List<Appointment> list = scheduleService.getUpcomingAppointments();
            appointmentModel.setRowCount(0);
            for (Appointment a : list) {
                appointmentModel.addRow(new Object[]{
                        a.getId(),
                        a.getPatientId(),
                        a.getAppointmentDateTime(),
                        a.getReason(),
                        a.getStatus()
                });
            }
        } catch (SQLException e) {
            showError("Eroare la incarcarea programarilor: " + e.getMessage());
        }
    }

    /**
     * Incarca vizitele pentru pacientul selectat si le afiseaza in tabel.
     */
    private void loadVisitsForSelectedPatient() {
        Patient p = getSelectedPatient();
        if (p == null) {
            showError("Selecteaza un pacient din lista.");
            return;
        }

        try {
            List<Visit> visits = scheduleService.getVisitsForPatient(p.getId());
            visitsModel.setRowCount(0);
            for (Visit v : visits) {
                visitsModel.addRow(new Object[]{
                        v.getId(),
                        v.getVisitDateTime(),
                        v.getDiagnosis(),
                        v.getNotes()
                });
            }
        } catch (SQLException e) {
            showError("Eroare la incarcarea vizitelor: " + e.getMessage());
        }
    }

    /**
     * Adauga o programare noua pentru pacientul selectat.
     *
     * Verifica formatul datei/orei si apeleaza serviciul pentru salvare.
     */
    private void onAddAppointment() {
        Patient p = getSelectedPatient();
        if (p == null) {
            showError("Selecteaza un pacient pentru programare.");
            return;
        }

        String dtText = txtApptDateTime.getText().trim();
        String reason = txtApptReason.getText().trim();
        String status = (String) cmbApptStatus.getSelectedItem();

        if (dtText.isEmpty()) {
            showError("Completeaza Data/Ora programarii.");
            return;
        }

        LocalDateTime dateTime;
        try {
            dateTime = LocalDateTime.parse(dtText, DATE_TIME_FORMATTER);
        } catch (DateTimeParseException ex) {
            showError("Format invalid pentru Data/Ora. Exemplu: 2025-01-15 10:30");
            return;
        }

        if (reason.isEmpty()) {
            reason = "(fara motiv specificat)";
        }

        if (status == null || status.isBlank()) {
            status = "PROGRAMAT";
        }

        Appointment a = new Appointment(p.getId(), dateTime, reason, status);

        try {
            scheduleService.addAppointment(a);
            clearAppointmentForm();
            loadUpcomingAppointments();
            showInfo("Programare adaugata cu succes.");
        } catch (SQLException e) {
            showError("Eroare la adaugarea programarii: " + e.getMessage());
        }
    }

    /**
     * Adauga o vizita noua pentru pacientul selectat.
     *
     * Verifica formatul datei/orei si apeleaza serviciul pentru salvare.
     */
    private void onAddVisit() {
        Patient p = getSelectedPatient();
        if (p == null) {
            showError("Selecteaza un pacient pentru vizita.");
            return;
        }

        String dtText = txtVisitDateTime.getText().trim();
        String diagnosis = txtVisitDiagnosis.getText().trim();
        String notes = txtVisitNotes.getText().trim();

        if (dtText.isEmpty()) {
            showError("Completeaza Data/Ora vizitei.");
            return;
        }

        LocalDateTime dateTime;
        try {
            dateTime = LocalDateTime.parse(dtText, DATE_TIME_FORMATTER);
        } catch (DateTimeParseException ex) {
            showError("Format invalid pentru Data/Ora. Exemplu: 2025-01-15 10:30");
            return;
        }

        if (diagnosis.isEmpty()) {
            diagnosis = "(diagnostic necompletat)";
        }

        Visit v = new Visit(p.getId(), dateTime, diagnosis, notes);

        try {
            scheduleService.addVisit(v);
            clearVisitForm();
            loadVisitsForSelectedPatient();
            showInfo("Vizita adaugata cu succes.");
        } catch (SQLException e) {
            showError("Eroare la adaugarea vizitei: " + e.getMessage());
        }
    }

    /**
     * Reseteaza formularul pentru programare.
     */
    private void clearAppointmentForm() {
        txtApptDateTime.setText("");
        txtApptReason.setText("");
        cmbApptStatus.setSelectedIndex(0);
    }

    /**
     * Reseteaza formularul pentru vizita.
     */
    private void clearVisitForm() {
        txtVisitDateTime.setText("");
        txtVisitDiagnosis.setText("");
        txtVisitNotes.setText("");
    }

    /**
     * Afiseaza un mesaj de eroare.
     *
     * @param msg mesajul afisat
     */
    private void showError(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Eroare", JOptionPane.ERROR_MESSAGE);
    }

    /**
     * Afiseaza un mesaj informativ.
     *
     * @param msg mesajul afisat
     */
    private void showInfo(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Info", JOptionPane.INFORMATION_MESSAGE);
    }
}
