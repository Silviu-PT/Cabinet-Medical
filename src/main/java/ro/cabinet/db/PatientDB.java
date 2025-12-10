package ro.cabinet.db;

import ro.cabinet.model.Patient;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PatientDB {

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

    public void deletePatient(int id) throws SQLException {
        String sql = "DELETE FROM PATIENTS WHERE ID = ?";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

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
            ps.setString(2, pattern.replace("%", "")); // dacă vrei strictă pe CNP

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