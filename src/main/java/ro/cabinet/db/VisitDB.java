package ro.cabinet.db;

import ro.cabinet.model.Visit;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VisitDB {

    public void addVisit(Visit v) throws SQLException {
        String sql = "INSERT INTO VISITS (PATIENT_ID, VISIT_DATETIME, DIAGNOSIS, NOTES) VALUES (?, ?, ?, ?)";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, v.getPatientId());
            ps.setTimestamp(2, Timestamp.valueOf(v.getVisitDateTime()));
            ps.setString(3, v.getDiagnosis());
            ps.setString(4, v.getNotes());

            ps.executeUpdate();
        }
    }

    public List<Visit> getVisitsForPatient(int patientId) throws SQLException {
        List<Visit> visits = new ArrayList<>();

        String sql = "SELECT ID, PATIENT_ID, VISIT_DATETIME, DIAGNOSIS, NOTES " +
                "FROM VISITS WHERE PATIENT_ID = ? ORDER BY VISIT_DATETIME DESC";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, patientId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Visit v = new Visit(
                            rs.getInt("ID"),
                            rs.getInt("PATIENT_ID"),
                            rs.getTimestamp("VISIT_DATETIME").toLocalDateTime(),
                            rs.getString("DIAGNOSIS"),
                            rs.getString("NOTES")
                    );
                    visits.add(v);
                }
            }
        }

        return visits;
    }
}