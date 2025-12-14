package ro.cabinet.db;

import ro.cabinet.model.Appointment;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Clasă de acces la baza de date pentru operațiile asupra programărilor medicale.
 * <p>
 * Această clasă gestionează inserarea și interogarea programărilor
 * folosind instrucțiuni SQL și conexiunea la baza de date.
 * </p>
 */
public class AppointmentDB {

    /**
     * Adaugă o programare medicală în baza de date.
     *
     * @param a obiectul {@link Appointment} care conține datele programării
     * @throws SQLException dacă apare o eroare la executarea interogării SQL
     */
    public void addAppointment(Appointment a) throws SQLException {
        String sql = "INSERT INTO APPOINTMENTS (PATIENT_ID, APPOINTMENT_DATETIME, REASON, STATUS) " +
                "VALUES (?, ?, ?, ?)";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, a.getPatientId());
            ps.setTimestamp(2, Timestamp.valueOf(a.getAppointmentDateTime()));
            ps.setString(3, a.getReason());
            ps.setString(4, a.getStatus());

            ps.executeUpdate();
        }
    }

    /**
     * Returnează lista programărilor viitoare.
     * <p>
     * Sunt selectate doar programările a căror dată este mai mare sau egală
     * cu momentul curent.
     * </p>
     *
     * @return lista programărilor viitoare
     * @throws SQLException dacă apare o eroare la executarea interogării SQL
     */
    public List<Appointment> getUpcomingAppointments() throws SQLException {
        List<Appointment> list = new ArrayList<>();

        String sql = "SELECT ID, PATIENT_ID, APPOINTMENT_DATETIME, REASON, STATUS " +
                "FROM APPOINTMENTS " +
                "WHERE APPOINTMENT_DATETIME >= SYSTIMESTAMP " +
                "ORDER BY APPOINTMENT_DATETIME";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Appointment a = new Appointment(
                        rs.getInt("ID"),
                        rs.getInt("PATIENT_ID"),
                        rs.getTimestamp("APPOINTMENT_DATETIME").toLocalDateTime(),
                        rs.getString("REASON"),
                        rs.getString("STATUS")
                );
                list.add(a);
            }
        }

        return list;
    }
}