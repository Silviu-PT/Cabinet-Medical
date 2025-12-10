package ro.cabinet.service;

import ro.cabinet.db.PatientDB;
import ro.cabinet.model.Patient;

import java.sql.SQLException;
import java.util.List;

public class PatientService {

    private final PatientDB patientDB = new PatientDB();

    public List<Patient> getAllPatients() throws SQLException {
        return patientDB.getAllPatients();
    }

    public void addPatient(Patient p) throws SQLException {
        if (p.getName() == null || p.getName().isBlank()) {
            throw new IllegalArgumentException("Numele nu poate fi gol.");
        }
        if (p.getCnp() == null || p.getCnp().length() != 13) {
            throw new IllegalArgumentException("CNP invalid (trebuie 13 caractere).");
        }
        patientDB.addPatient(p);
    }

    public void updatePatient(Patient p) throws SQLException {
        patientDB.updatePatient(p);
    }

    public void deletePatient(int id) throws SQLException {
        patientDB.deletePatient(id);
    }

    public List<Patient> searchPatients(String text) throws SQLException {
        if (text == null || text.isBlank()) {
            return getAllPatients();
        }
        return patientDB.searchPatientsByNameOrCnp(text);
    }
}
