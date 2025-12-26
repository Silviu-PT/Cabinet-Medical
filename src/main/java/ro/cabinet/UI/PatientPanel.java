package ro.cabinet.UI;

import ro.cabinet.model.Patient;
import ro.cabinet.service.PatientService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class PatientPanel extends JPanel {

    private final PatientService patientService = new PatientService();

    private JTable table;
    private DefaultTableModel tableModel;

    private JTextField txtName;
    private JTextField txtCnp;
    private JTextField txtPhone;
    private JTextField txtDiagnosis;
    private JTextField txtSearch;

    public PatientPanel() {
        setLayout(new BorderLayout());
        initComponents();
        loadPatients();
    }

    private void initComponents() {
        // ===== TABEL PACIENȚI =====
        tableModel = new DefaultTableModel(
                new Object[]{"ID", "Nume", "CNP", "Telefon", "Diagnostic"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // nu permitem editarea directă
            }
        };
        table = new JTable(tableModel);

        add(new JScrollPane(table), BorderLayout.CENTER);

        // ===== FORMULAR JOS =====
        JPanel formPanel = new JPanel(new GridLayout(2, 1));

        // linia 1: câmpuri
        JPanel row1 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        txtName = new JTextField(15);
        txtCnp = new JTextField(10);
        txtPhone = new JTextField(10);
        txtDiagnosis = new JTextField(15);

        row1.add(new JLabel("Nume:"));
        row1.add(txtName);
        row1.add(new JLabel("CNP:"));
        row1.add(txtCnp);
        row1.add(new JLabel("Telefon:"));
        row1.add(txtPhone);
        row1.add(new JLabel("Diagnostic:"));
        row1.add(txtDiagnosis);

        // linia 2: butoane + căutare
        JPanel row2 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnAdd = new JButton("Adaugă pacient");
        JButton btnEdit = new JButton("Modifică pacient");   // <--- nou
        JButton btnDelete = new JButton("Șterge pacient");
        JButton btnRefresh = new JButton("Reîncarcă");

        txtSearch = new JTextField(15);
        JButton btnSearch = new JButton("Caută");

        row2.add(btnAdd);
        row2.add(btnEdit);       // <--- adăugat în UI
        row2.add(btnDelete);
        row2.add(btnRefresh);
        row2.add(new JLabel("Caută (nume/CNP):"));
        row2.add(txtSearch);
        row2.add(btnSearch);

        formPanel.add(row1);
        formPanel.add(row2);

        add(formPanel, BorderLayout.SOUTH);

        // ===== LISTENERS =====
        btnAdd.addActionListener(e -> onAddPatient());
        btnEdit.addActionListener(e -> onEditPatient());       // <--- handler nou
        btnDelete.addActionListener(e -> onDeletePatient());
        btnRefresh.addActionListener(e -> loadPatients());
        btnSearch.addActionListener(e -> onSearch());
    }

    private void loadPatients() {
        try {
            List<Patient> patients = patientService.getAllPatients();
            refreshTable(patients);
        } catch (SQLException e) {
            showError("Eroare la încărcarea pacienților: " + e.getMessage());
        }
    }

    private void refreshTable(List<Patient> patients) {
        tableModel.setRowCount(0);
        for (Patient p : patients) {
            tableModel.addRow(new Object[]{
                    p.getId(),
                    p.getName(),
                    p.getCnp(),
                    p.getPhone(),
                    p.getCurrentDiagnosis()
            });
        }
    }

    private void onAddPatient() {
        String name = txtName.getText();
        String cnp = txtCnp.getText();
        String phone = txtPhone.getText();
        String diagnosis = txtDiagnosis.getText();

        try {
            Patient p = new Patient(name, cnp, phone, diagnosis);
            patientService.addPatient(p);
            clearForm();
            loadPatients();
            showInfo("Pacient adăugat cu succes.");
        } catch (IllegalArgumentException ex) {
            showError("Date invalide: " + ex.getMessage());
        } catch (SQLException ex) {
            showError("Eroare la salvarea pacientului: " + ex.getMessage());
        }
    }

    private void onEditPatient() {
        int row = table.getSelectedRow();
        if (row == -1) {
            showError("Selectează mai întâi un pacient din tabel pe care vrei să-l modifici.");
            return;
        }

        // citim datele existente din tabel
        int id = (int) tableModel.getValueAt(row, 0);
        String currentName = (String) tableModel.getValueAt(row, 1);
        String currentCnp = (String) tableModel.getValueAt(row, 2);
        String currentPhone = (String) tableModel.getValueAt(row, 3);
        String currentDiag = (String) tableModel.getValueAt(row, 4);

        // creăm câmpuri de editare precompletate
        JTextField fieldName = new JTextField(currentName, 15);
        JTextField fieldCnp = new JTextField(currentCnp, 13);
        JTextField fieldPhone = new JTextField(currentPhone, 15);
        JTextField fieldDiag = new JTextField(currentDiag, 20);

        JPanel panel = new JPanel(new GridLayout(4, 2, 5, 5));
        panel.add(new JLabel("Nume:"));
        panel.add(fieldName);
        panel.add(new JLabel("CNP (13 cifre):"));
        panel.add(fieldCnp);
        panel.add(new JLabel("Telefon:"));
        panel.add(fieldPhone);
        panel.add(new JLabel("Diagnostic:"));
        panel.add(fieldDiag);

        int result = JOptionPane.showConfirmDialog(
                this,
                panel,
                "Modifică pacient (ID " + id + ")",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (result == JOptionPane.OK_OPTION) {
            String newName = fieldName.getText().trim();
            String newCnp = fieldCnp.getText().trim();
            String newPhone = fieldPhone.getText().trim();
            String newDiag = fieldDiag.getText().trim();

            try {
                // aceleași validări ca la add
                if (newName.isEmpty()) {
                    throw new IllegalArgumentException("Numele nu poate fi gol.");
                }
                if (newCnp.length() != 13) {
                    throw new IllegalArgumentException("CNP invalid (trebuie 13 caractere).");
                }

                Patient updated = new Patient(id, newName, newCnp, newPhone, newDiag);
                patientService.updatePatient(updated);

                loadPatients();  // reîncărcăm tabelul
                showInfo("Pacient modificat cu succes.");

            } catch (IllegalArgumentException ex) {
                showError("Date invalide: " + ex.getMessage());
            } catch (SQLException ex) {
                showError("Eroare la actualizarea pacientului: " + ex.getMessage());
            }
        }
    }

    private void onDeletePatient() {
        int row = table.getSelectedRow();
        if (row == -1) {
            showError("Selectează un pacient din tabel.");
            return;
        }

        int id = (int) tableModel.getValueAt(row, 0);
        int confirm = JOptionPane.showConfirmDialog(this,
                "Sigur dorești să ștergi pacientul cu ID " + id + "?",
                "Confirmare",
                JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            try {
                patientService.deletePatient(id);
                loadPatients();
                showInfo("Pacient șters.");
            } catch (SQLException e) {
                showError("Eroare la ștergere: " + e.getMessage());
            }
        }
    }

    private void onSearch() {
        String text = txtSearch.getText();
        try {
            List<Patient> patients = patientService.searchPatients(text);
            refreshTable(patients);
        } catch (SQLException e) {
            showError("Eroare la căutare: " + e.getMessage());
        }
    }

    private void clearForm() {
        txtName.setText("");
        txtCnp.setText("");
        txtPhone.setText("");
        txtDiagnosis.setText("");
    }

    private void showError(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Eroare", JOptionPane.ERROR_MESSAGE);
    }

    private void showInfo(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Info", JOptionPane.INFORMATION_MESSAGE);
    }
}