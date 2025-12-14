package ro.cabinet.db;

import ro.cabinet.model.Visit;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Clasă de acces la baza de date pentru operațiile asupra vizitelor medicale.
 * <p>
 * Această clasă este responsabilă exclusiv de interacțiunea cu baza de date,
 * conținând instrucțiuni SQL pentru inserarea și interogarea vizitelor.
 * </p>
 */
public class VisitDB {

    /**
     * Adaugă o vizită medicală în baza de date.
     *
     * @param v obiectul {@link Visit} care conține datele vizitei
     * @throws SQLException dacă apare o eroare la executarea interogării SQL
     */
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

    /**
     * Returnează lista vizitelor medicale asociate unui pacient.
     * <p>
     * Vizitele sunt ordonate descrescător după data și ora vizitei.
     * </p>
     *
     * @param patientId identificatorul pacientului
     * @return lista vizitelor pacientului
     * @throws SQLException dacă apare o eroare la executarea interogării SQL
     */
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