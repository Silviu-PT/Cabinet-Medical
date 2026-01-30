package ro.cabinet.UI;

import ro.cabinet.model.Patient;
import ro.cabinet.service.PatientService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

/**
 * Clasa PatientPanel reprezinta panoul de gestionare a pacientilor.
 *
 * Aceasta clasa afiseaza lista pacientilor intr-un tabel
 * si ofera functionalitati pentru adaugare, modificare,
 * stergere si cautare pacienti.
 */
public class PatientPanel extends JPanel {

    /**
     * Serviciu utilizat pentru operatiile CRUD asupra pacientilor.
     */
    private final PatientService patientService = new PatientService();

    /**
     * Tabelul in care sunt afisati pacientii.
     */
    private JTable table;

    /**
     * Modelul de date asociat tabelului pacientilor.
     */
    private DefaultTableModel tableModel;

    /**
     * Campuri de introducere pentru datele pacientului.
     */
    private JTextField txtName;
    private JTextField txtCnp;
    private JTextField txtPhone;
    private JTextField txtDiagnosis;
    private JTextField txtSearch;

    /**
     * Constructorul clasei PatientPanel.
     *
     * Initializeaza panoul, componentele grafice
     * si incarca lista pacientilor.
     */
    public PatientPanel() {
        setLayout(new BorderLayout());
        initComponents();
        loadPatients();
    }

    /**
     * Creeaza si initializeaza componentele grafice ale panoului.
     */
    private void initComponents() {
        // TABEL PACIENTI
        tableModel = new DefaultTableModel(
                new Object[]{"ID", "Nume", "CNP", "Telefon", "Diagnostic"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // FORMULAR
        JPanel formPanel = new JPanel(new GridLayout(2, 1));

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

        JPanel row2 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnAdd = new JButton("Adauga pacient");
        JButton btnEdit = new JButton("Modifica pacient");
        JButton btnDelete = new JButton("Sterge pacient");
        JButton btnRefresh = new JButton("Reincarca");

        txtSearch = new JTextField(15);
        JButton btnSearch = new JButton("Cauta");

        row2.add(btnAdd);
        row2.add(btnEdit);
        row2.add(btnDelete);
        row2.add(btnRefresh);
        row2.add(new JLabel("Cauta (nume/CNP):"));
        row2.add(txtSearch);
        row2.add(btnSearch);

        formPanel.add(row1);
        formPanel.add(row2);

        add(formPanel, BorderLayout.SOUTH);

        btnAdd.addActionListener(e -> onAddPatient());
        btnEdit.addActionListener(e -> onEditPatient());
        btnDelete.addActionListener(e -> onDeletePatient());
        btnRefresh.addActionListener(e -> loadPatients());
        btnSearch.addActionListener(e -> onSearch());
    }

    /**
     * Incarca lista pacientilor din baza de date.
     */
    private void loadPatients() {
        try {
            List<Patient> patients = patientService.getAllPatients();
            refreshTable(patients);
        } catch (SQLException e) {
            showError("Eroare la incarcarea pacientilor: " + e.getMessage());
        }
    }

    /**
     * Actualizeaza continutul tabelului cu o lista de pacienti.
     *
     * @param patients lista de pacienti care va fi afisata
     */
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

    /**
     * Gestioneaza adaugarea unui pacient nou.
     */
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
            showInfo("Pacient adaugat cu succes.");
        } catch (IllegalArgumentException ex) {
            showError("Date invalide: " + ex.getMessage());
        } catch (SQLException ex) {
            showError("Eroare la salvarea pacientului: " + ex.getMessage());
        }
    }

    /**
     * Gestioneaza modificarea unui pacient selectat.
     */
    private void onEditPatient() {
        int row = table.getSelectedRow();
        if (row == -1) {
            showError("Selecteaza un pacient din tabel.");
            return;
        }

        int id = (int) tableModel.getValueAt(row, 0);
        String currentName = (String) tableModel.getValueAt(row, 1);
        String currentCnp = (String) tableModel.getValueAt(row, 2);
        String currentPhone = (String) tableModel.getValueAt(row, 3);
        String currentDiag = (String) tableModel.getValueAt(row, 4);

        JTextField fieldName = new JTextField(currentName, 15);
        JTextField fieldCnp = new JTextField(currentCnp, 13);
        JTextField fieldPhone = new JTextField(currentPhone, 15);
        JTextField fieldDiag = new JTextField(currentDiag, 20);

        JPanel panel = new JPanel(new GridLayout(4, 2, 5, 5));
        panel.add(new JLabel("Nume:"));
        panel.add(fieldName);
        panel.add(new JLabel("CNP:"));
        panel.add(fieldCnp);
        panel.add(new JLabel("Telefon:"));
        panel.add(fieldPhone);
        panel.add(new JLabel("Diagnostic:"));
        panel.add(fieldDiag);

        int result = JOptionPane.showConfirmDialog(
                this,
                panel,
                "Modifica pacient (ID " + id + ")",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (result == JOptionPane.OK_OPTION) {
            try {
                Patient updated = new Patient(
                        id,
                        fieldName.getText().trim(),
                        fieldCnp.getText().trim(),
                        fieldPhone.getText().trim(),
                        fieldDiag.getText().trim()
                );
                patientService.updatePatient(updated);
                loadPatients();
                showInfo("Pacient modificat cu succes.");
            } catch (IllegalArgumentException ex) {
                showError("Date invalide: " + ex.getMessage());
            } catch (SQLException ex) {
                showError("Eroare la actualizarea pacientului: " + ex.getMessage());
            }
        }
    }

    /**
     * Gestioneaza stergerea unui pacient selectat.
     */
    private void onDeletePatient() {
        int row = table.getSelectedRow();
        if (row == -1) {
            showError("Selecteaza un pacient din tabel.");
            return;
        }

        int id = (int) tableModel.getValueAt(row, 0);
        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Sigur doresti sa stergi pacientul cu ID " + id + "?",
                "Confirmare",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            try {
                patientService.deletePatient(id);
                loadPatients();
                showInfo("Pacient sters.");
            } catch (SQLException e) {
                showError("Eroare la stergere: " + e.getMessage());
            }
        }
    }

    /**
     * Gestioneaza cautarea pacientilor dupa nume sau CNP.
     */
    private void onSearch() {
        String text = txtSearch.getText();
        try {
            List<Patient> patients = patientService.searchPatients(text);
            refreshTable(patients);
        } catch (SQLException e) {
            showError("Eroare la cautare: " + e.getMessage());
        }
    }

    /**
     * Goleste campurile formularului.
     */
    private void clearForm() {
        txtName.setText("");
        txtCnp.setText("");
        txtPhone.setText("");
        txtDiagnosis.setText("");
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
