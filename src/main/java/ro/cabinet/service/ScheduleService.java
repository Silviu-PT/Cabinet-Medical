package ro.cabinet.service;

import ro.cabinet.db.AppointmentDB;
import ro.cabinet.db.VisitDB;
import ro.cabinet.model.Appointment;
import ro.cabinet.model.Visit;

import java.sql.SQLException;
import java.util.List;

public class ScheduleService {

    private final VisitDB visitDB = new VisitDB();
    private final AppointmentDB appointmentDB = new AppointmentDB();

    public void addVisit(Visit v) throws SQLException {
        visitDB.addVisit(v);
    }

    public List<Visit> getVisitsForPatient(int patientId) throws SQLException {
        return visitDB.getVisitsForPatient(patientId);
    }

    public void addAppointment(Appointment a) throws SQLException {
        appointmentDB.addAppointment(a);
    }

    public List<Appointment> getUpcomingAppointments() throws SQLException {
        return appointmentDB.getUpcomingAppointments();
    }
}
