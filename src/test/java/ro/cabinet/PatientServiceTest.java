package ro.cabinet;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import ro.cabinet.db.PatientDB;
import ro.cabinet.model.Patient;
import ro.cabinet.service.PatientService;

import java.sql.SQLException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PatientServiceTest {

    private PatientDB patientDB;
    private PatientService patientService;

    @BeforeEach
    void setup() {
        patientDB = Mockito.mock(PatientDB.class);
        patientService = new PatientService(patientDB);
    }


    @Test
    void addPatient_numeGol_aruncaExceptie() {
        Patient p = new Patient();
        p.setName("");
        p.setCnp("1960101223344");

        IllegalArgumentException ex =
                assertThrows(IllegalArgumentException.class,
                        () -> patientService.addPatient(p));

        assertTrue(ex.getMessage().contains("Numele"));
        verifyNoInteractions(patientDB);
    }

    @Test
    void addPatient_cnpInvalid_aruncaExceptie() {
        Patient p = new Patient();
        p.setName("Popescu Ion");
        p.setCnp("123");

        IllegalArgumentException ex =
                assertThrows(IllegalArgumentException.class,
                        () -> patientService.addPatient(p));

        assertTrue(ex.getMessage().contains("CNP"));
        verifyNoInteractions(patientDB);
    }

    @Test
    void addPatient_dateValide_salveazaInDB() throws SQLException {
        Patient p = new Patient();
        p.setName("Popescu Ion");
        p.setCnp("1960101223344");

        assertDoesNotThrow(() -> patientService.addPatient(p));

        verify(patientDB, times(1)).addPatient(p);
    }


    @Test
    void searchPatients_textGol_returneazaTot() throws SQLException {
        when(patientDB.getAllPatients()).thenReturn(List.of());

        List<Patient> result = patientService.searchPatients("");

        verify(patientDB, times(1)).getAllPatients();
        assertNotNull(result);
    }

    @Test
    void searchPatients_textValid_cautaInDB() throws SQLException {
        when(patientDB.searchPatientsByNameOrCnp("Ion"))
                .thenReturn(List.of(new Patient()));

        List<Patient> result = patientService.searchPatients("Ion");

        verify(patientDB, times(1))
                .searchPatientsByNameOrCnp("Ion");

        assertEquals(1, result.size());
    }
}