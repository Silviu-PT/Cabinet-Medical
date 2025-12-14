package ro.cabinet.service;

import ro.cabinet.db.AppointmentDB;
import ro.cabinet.db.VisitDB;
import ro.cabinet.model.Appointment;
import ro.cabinet.model.Visit;

import java.sql.SQLException;
import java.util.List;

/**
 * Service responsabil cu gestionarea programărilor și a vizitelor medicale.
 * <p>
 * Această clasă face legătura între interfața aplicației și
 * stratul de acces la baza de date, delegând operațiile către
 * {@link ro.cabinet.db.VisitDB} și {@link ro.cabinet.db.AppointmentDB}.
 * </p>
 */
public class ScheduleService {

    private final VisitDB visitDB;
    private final AppointmentDB appointmentDB;

    /**
     * Creează un obiect {@code ScheduleService} folosind implementările
     * implicite pentru accesul la baza de date.
     * <p>
     * Acest constructor este utilizat în execuția normală a aplicației,
     * inițializând intern obiectele {@link VisitDB} și
     * {@link AppointmentDB}.
     * </p>
     */
    public ScheduleService() {
        this.visitDB = new VisitDB();
        this.appointmentDB = new AppointmentDB();
    }

    /**
     * Creează un obiect {@code ScheduleService} folosind instanțe
     * furnizate pentru accesul la baza de date.
     * <p>
     * Acest constructor este utilizat în special pentru testare,
     * permițând injectarea unor obiecte simulate sau alternative
     * pentru {@link VisitDB} și {@link AppointmentDB}.
     * </p>
     *
     * @param visitDB instanța utilizată pentru gestionarea vizitelor
     * @param appointmentDB instanța utilizată pentru gestionarea programărilor
     */
    public ScheduleService(VisitDB visitDB, AppointmentDB appointmentDB) {
        this.visitDB = visitDB;
        this.appointmentDB = appointmentDB;
    }

    /**
     * Adaugă o vizită medicală pentru un pacient.
     *
     * @param v obiectul {@link Visit} care conține datele vizitei
     * @throws SQLException dacă apare o eroare la nivelul bazei de date
     */
    public void addVisit(Visit v) throws SQLException {
        visitDB.addVisit(v);
    }

    /**
     * Returnează lista tuturor vizitelor asociate unui pacient.
     *
     * @param patientId identificatorul pacientului
     * @return lista de vizite ale pacientului
     * @throws SQLException dacă apare o eroare la nivelul bazei de date
     */
    public List<Visit> getVisitsForPatient(int patientId) throws SQLException {
        return visitDB.getVisitsForPatient(patientId);
    }

    /**
     * Adaugă o programare medicală.
     *
     * @param a obiectul {@link Appointment} care conține datele programării
     * @throws SQLException dacă apare o eroare la nivelul bazei de date
     */
    public void addAppointment(Appointment a) throws SQLException {
        appointmentDB.addAppointment(a);
    }


    /**
     * Returnează lista programărilor viitoare.
     *
     * @return lista programărilor viitoare
     * @throws SQLException dacă apare o eroare la nivelul bazei de date
     */
    public List<Appointment> getUpcomingAppointments() throws SQLException {
        return appointmentDB.getUpcomingAppointments();
    }
}
