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

public class SchedulePanel extends JPanel {

    private final ScheduleService scheduleService = new ScheduleService();
    private final PatientService patientService = new PatientService();

    // Combo pentru selectarea pacientului
    private JComboBox<Patient> cmbPatient;

    // Tabele
    private JTable tblAppointments;
    private DefaultTableModel appointmentModel;

    private JTable tblVisits;
    private DefaultTableModel visitsModel;

    // Form programare
    private JTextField txtApptDateTime; // 2025-01-15 10:30
    private JTextField txtApptReason;
    private JComboBox<String> cmbApptStatus;

    // Form vizită
    private JTextField txtVisitDateTime; // 2025-01-15 10:30
    private JTextField txtVisitDiagnosis;
    private JTextField txtVisitNotes;

    private final DateTimeFormatter DATE_TIME_FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public SchedulePanel() {
        setLayout(new BorderLayout());
        initComponents();
        loadPatientsIntoCombo();
        loadUpcomingAppointments();
    }

    private void initComponents() {
        // ====== NORD: Selectare pacient + butoane ======
        JPanel northPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));

        cmbPatient = new JComboBox<>();
        JButton btnReloadPatients = new JButton("Reîncarcă pacienți");
        JButton btnLoadVisits = new JButton("Încarcă vizitele pacientului");

        northPanel.add(new JLabel("Pacient:"));
        northPanel.add(cmbPatient);
        northPanel.add(btnReloadPatients);
        northPanel.add(btnLoadVisits);

        add(northPanel, BorderLayout.NORTH);

        // ====== CENTRU: 2 tabele (programări sus, vizite jos) ======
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
        splitPane.setResizeWeight(0.5); // jumate-jumate

        add(splitPane, BorderLayout.CENTER);

        // ====== SUD: două formulare – programări și vizite ======
        JPanel southPanel = new JPanel(new GridLayout(2, 1));

        // --- Formular Programare ---
        JPanel apptPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));

        txtApptDateTime = new JTextField(14);
        txtApptReason = new JTextField(15);
        cmbApptStatus = new JComboBox<>(new String[]{"PROGRAMAT", "ANULAT"});

        JButton btnAddAppointment = new JButton("Adaugă programare");

        apptPanel.setBorder(BorderFactory.createTitledBorder("Programare nouă"));
        apptPanel.add(new JLabel("Data/Ora (yyyy-MM-dd HH:mm):"));
        apptPanel.add(txtApptDateTime);
        apptPanel.add(new JLabel("Motiv:"));
        apptPanel.add(txtApptReason);
        apptPanel.add(new JLabel("Status:"));
        apptPanel.add(cmbApptStatus);
        apptPanel.add(btnAddAppointment);

        // --- Formular Vizită ---
        JPanel visitPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));

        txtVisitDateTime = new JTextField(14);
        txtVisitDiagnosis = new JTextField(15);
        txtVisitNotes = new JTextField(20);

        JButton btnAddVisit = new JButton("Adaugă vizită");

        visitPanel.setBorder(BorderFactory.createTitledBorder("Vizită nouă (istoric)"));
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

        // ====== LISTENERS ======
        btnLoadVisits.addActionListener(e -> {
            Patient selectedBefore = getSelectedPatient(); // reținem pacientul ales

            loadPatientsIntoCombo(); // reîncarcăm lista

            if (selectedBefore != null) {
                selectPatientById(selectedBefore.getId()); // restaurăm selecția
            }

            loadVisitsForSelectedPatient(); // încărcăm vizitele pentru pacientul corect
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

    private void loadPatientsIntoCombo() {
        cmbPatient.removeAllItems();
        try {
            List<Patient> patients = patientService.getAllPatients();
            for (Patient p : patients) {
                cmbPatient.addItem(p);
            }
        } catch (SQLException e) {
            showError("Eroare la încărcarea pacienților pentru combo: " + e.getMessage());
        }
    }

    private Patient getSelectedPatient() {
        Object selected = cmbPatient.getSelectedItem();
        if (selected instanceof Patient) {
            return (Patient) selected;
        }
        return null;
    }
    private void selectPatientById(int id) {
        for (int i = 0; i < cmbPatient.getItemCount(); i++) {
            Patient p = cmbPatient.getItemAt(i);
            if (p.getId() == id) {
                cmbPatient.setSelectedIndex(i);
                return;
            }
        }
    }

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
            showError("Eroare la încărcarea programărilor: " + e.getMessage());
        }
    }

    private void loadVisitsForSelectedPatient() {
        Patient p = getSelectedPatient();
        if (p == null) {
            showError("Selectează un pacient din listă.");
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
            showError("Eroare la încărcarea vizitelor: " + e.getMessage());
        }
    }

    private void onAddAppointment() {
        Patient p = getSelectedPatient();
        if (p == null) {
            showError("Selectează un pacient pentru programare.");
            return;
        }

        String dtText = txtApptDateTime.getText().trim();
        String reason = txtApptReason.getText().trim();
        String status = (String) cmbApptStatus.getSelectedItem();

        if (dtText.isEmpty()) {
            showError("Completează Data/Ora programării.");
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
            reason = "(fără motiv specificat)";
        }

        if (status == null || status.isBlank()) {
            status = "PROGRAMAT";
        }

        Appointment a = new Appointment(p.getId(), dateTime, reason, status);

        try {
            scheduleService.addAppointment(a);
            clearAppointmentForm();
            loadUpcomingAppointments();
            showInfo("Programare adăugată cu succes.");
        } catch (SQLException e) {
            showError("Eroare la adăugarea programării: " + e.getMessage());
        }
    }

    private void onAddVisit() {
        Patient p = getSelectedPatient();
        if (p == null) {
            showError("Selectează un pacient pentru vizită.");
            return;
        }

        String dtText = txtVisitDateTime.getText().trim();
        String diagnosis = txtVisitDiagnosis.getText().trim();
        String notes = txtVisitNotes.getText().trim();

        if (dtText.isEmpty()) {
            showError("Completează Data/Ora vizitei.");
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
            showInfo("Vizită adăugată cu succes.");
        } catch (SQLException e) {
            showError("Eroare la adăugarea vizitei: " + e.getMessage());
        }
    }

    private void clearAppointmentForm() {
        txtApptDateTime.setText("");
        txtApptReason.setText("");
        cmbApptStatus.setSelectedIndex(0);
    }

    private void clearVisitForm() {
        txtVisitDateTime.setText("");
        txtVisitDiagnosis.setText("");
        txtVisitNotes.setText("");
    }

    private void showError(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Eroare", JOptionPane.ERROR_MESSAGE);
    }

    private void showInfo(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Info", JOptionPane.INFORMATION_MESSAGE);
    }
}