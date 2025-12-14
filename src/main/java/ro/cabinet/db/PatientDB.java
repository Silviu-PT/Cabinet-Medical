package ro.cabinet.db;

import ro.cabinet.model.Patient;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;


/**
 * Clasă de acces la baza de date pentru operațiile asupra pacienților.
 * <p>
 * Această clasă conține metode pentru gestionarea pacienților
 * (operații CRUD și căutare), folosind interogări SQL.
 * </p>
 */
public class PatientDB {

    /**
     * Returnează lista tuturor pacienților existenți în baza de date.
     *
     * @return lista de pacienți
     * @throws SQLException dacă apare o eroare la executarea interogării SQL
     */
    public List<Patient> getAllPatients() throws SQLException {
        List<Patient> patients = new ArrayList<>();

        String sql = "SELECT ID, NAME, CNP, PHONE, CURRENT_DIAGNOSIS FROM PATIENTS ORDER BY NAME";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Patient p = new Patient(
                        rs.getInt("ID"),
                        rs.getString("NAME"),
                        rs.getString("CNP"),
                        rs.getString("PHONE"),
                        rs.getString("CURRENT_DIAGNOSIS")
                );
                patients.add(p);
            }
        }

        return patients;
    }

    /**
     * Adaugă un pacient nou în baza de date.
     *
     * @param p obiectul {@link Patient} care conține datele pacientului
     * @throws SQLException dacă apare o eroare la executarea interogării SQL
     */
    public void addPatient(Patient p) throws SQLException {
        String sql = "INSERT INTO PATIENTS (NAME, CNP, PHONE, CURRENT_DIAGNOSIS) VALUES (?, ?, ?, ?)";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, p.getName());
            ps.setString(2, p.getCnp());
            ps.setString(3, p.getPhone());
            ps.setString(4, p.getCurrentDiagnosis());

            ps.executeUpdate();
        }
    }


    /**
     * Actualizează datele unui pacient existent.
     *
     * @param p obiectul {@link Patient} care conține datele actualizate
     * @throws SQLException dacă apare o eroare la executarea interogării SQL
     */
    public void updatePatient(Patient p) throws SQLException {
        String sql = "UPDATE PATIENTS SET NAME = ?, CNP = ?, PHONE = ?, CURRENT_DIAGNOSIS = ? WHERE ID = ?";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, p.getName());
            ps.setString(2, p.getCnp());
            ps.setString(3, p.getPhone());
            ps.setString(4, p.getCurrentDiagnosis());
            ps.setInt(5, p.getId());

            ps.executeUpdate();
        }
    }

    /**
     * Șterge un pacient din baza de date după identificator.
     *
     * @param id identificatorul pacientului
     * @throws SQLException dacă apare o eroare la executarea interogării SQL
     */
    public void deletePatient(int id) throws SQLException {
        String sql = "DELETE FROM PATIENTS WHERE ID = ?";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }


    /**
     * Caută pacienți după nume sau CNP.
     * <p>
     * Căutarea după nume nu ține cont de litere mari sau mici.
     * </p>
     *
     * @param text textul utilizat pentru căutare
     * @return lista pacienților care corespund criteriului de căutare
     * @throws SQLException dacă apare o eroare la executarea interogării SQL
     */
    public List<Patient> searchPatientsByNameOrCnp(String text) throws SQLException {
        List<Patient> patients = new ArrayList<>();

        String sql = "SELECT ID, NAME, CNP, PHONE, CURRENT_DIAGNOSIS " +
                "FROM PATIENTS " +
                "WHERE LOWER(NAME) LIKE ? OR CNP LIKE ? " +
                "ORDER BY NAME";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            String pattern = "%" + text.toLowerCase() + "%";
            ps.setString(1, pattern);
            ps.setString(2, pattern.replace("%", ""));

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Patient p = new Patient(
                            rs.getInt("ID"),
                            rs.getString("NAME"),
                            rs.getString("CNP"),
                            rs.getString("PHONE"),
                            rs.getString("CURRENT_DIAGNOSIS")
                    );
                    patients.add(p);
                }
            }
        }

        return patients;
    }
}