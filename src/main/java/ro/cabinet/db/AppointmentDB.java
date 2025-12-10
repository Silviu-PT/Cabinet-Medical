package ro.cabinet.db;

import ro.cabinet.model.Appointment;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class AppointmentDB {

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