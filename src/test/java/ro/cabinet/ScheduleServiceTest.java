package ro.cabinet;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ro.cabinet.db.AppointmentDB;
import ro.cabinet.db.VisitDB;
import ro.cabinet.model.Appointment;
import ro.cabinet.model.Visit;
import ro.cabinet.service.ScheduleService;

import java.sql.SQLException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ScheduleServiceTest {

    private VisitDB visitDB;
    private AppointmentDB appointmentDB;
    private ScheduleService service;

    @BeforeEach
    void setup() {
        visitDB = mock(VisitDB.class);
        appointmentDB = mock(AppointmentDB.class);
        service = new ScheduleService(visitDB, appointmentDB);
    }

    // -----------------------
    // addVisit()
    // -----------------------

    @Test
    void addVisit_apeleazaVisitDB() throws SQLException {
        Visit v = new Visit(); // completează dacă ai constructor obligatoriu

        service.addVisit(v);

        verify(visitDB, times(1)).addVisit(v);
        verifyNoInteractions(appointmentDB);
    }

    @Test
    void addVisit_propagareSQLException() throws SQLException {
        Visit v = new Visit();
        doThrow(new SQLException("DB down")).when(visitDB).addVisit(v);

        assertThrows(SQLException.class, () -> service.addVisit(v));
    }

    // -----------------------
    // getVisitsForPatient()
    // -----------------------

    @Test
    void getVisitsForPatient_returneazaListaDinDB() throws SQLException {
        when(visitDB.getVisitsForPatient(7)).thenReturn(List.of(new Visit(), new Visit()));

        List<Visit> result = service.getVisitsForPatient(7);

        assertEquals(2, result.size());
        verify(visitDB, times(1)).getVisitsForPatient(7);
    }

    // -----------------------
    // addAppointment()
    // -----------------------

    @Test
    void addAppointment_apeleazaAppointmentDB() throws SQLException {
        Appointment a = new Appointment();

        service.addAppointment(a);

        verify(appointmentDB, times(1)).addAppointment(a);
        verifyNoInteractions(visitDB);
    }

    @Test
    void addAppointment_propagareSQLException() throws SQLException {
        Appointment a = new Appointment();
        doThrow(new SQLException("Insert failed")).when(appointmentDB).addAppointment(a);

        assertThrows(SQLException.class, () -> service.addAppointment(a));
    }

    // -----------------------
    // getUpcomingAppointments()
    // -----------------------

    @Test
    void getUpcomingAppointments_returneazaListaDinDB() throws SQLException {
        when(appointmentDB.getUpcomingAppointments()).thenReturn(List.of(new Appointment()));

        List<Appointment> result = service.getUpcomingAppointments();

        assertEquals(1, result.size());
        verify(appointmentDB, times(1)).getUpcomingAppointments();
    }
}
