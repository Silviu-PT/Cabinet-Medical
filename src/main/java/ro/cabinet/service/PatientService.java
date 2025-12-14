package ro.cabinet.service;

import ro.cabinet.db.PatientDB;
import ro.cabinet.model.Patient;

import java.sql.SQLException;
import java.util.List;


/**
 * Service care gestionează operațiile de tip CRUD pentru pacienți.
 * <p>
 * Clasa conține logică de validare a datelor înainte ca acestea
 * să fie persistate în baza de date.
 * </p>
 */
public class PatientService {

    private final PatientDB patientDB;

    /**
     * Creează un obiect {@code PatientService} folosind o instanță
     * specificată de {@link PatientDB}.
     * <p>
     * Acest constructor este utilizat în special pentru testare,
     * permițând injectarea unui obiect de tip {@code PatientDB} simulat.
     * </p>
     *
     * @param patientDB instanța utilizată pentru accesul la baza de date
     */
    public PatientService(PatientDB patientDB) {
        this.patientDB = patientDB;
    }

    /**
     * Creează un obiect {@code PatientService} folosind implementarea
     * implicită pentru accesul la baza de date.
     */
    public PatientService() {
        this.patientDB = new PatientDB();
    }

    /**
     * Returnează lista tuturor pacienților existenți.
     *
     * @return lista de pacienți
     * @throws SQLException dacă apare o eroare la nivelul bazei de date
     */
    public List<Patient> getAllPatients() throws SQLException {
        return patientDB.getAllPatients();
    }

    /**
     * Adaugă un pacient nou după validarea datelor.
     *
     * @param p pacientul de adăugat
     * @throws IllegalArgumentException dacă datele pacientului sunt invalide
     * @throws SQLException dacă apare o eroare la nivelul bazei de date
     */
    public void addPatient(Patient p) throws SQLException {
        if (p.getName() == null || p.getName().isBlank()) {
            throw new IllegalArgumentException("Numele nu poate fi gol.");
        }
        if (p.getCnp() == null || p.getCnp().length() != 13) {
            throw new IllegalArgumentException("CNP invalid (trebuie 13 caractere).");
        }
        patientDB.addPatient(p);
    }

    /**
     * Actualizează datele unui pacient existent.
     *
     * @param p pacientul cu datele actualizate
     * @throws SQLException dacă apare o eroare la nivelul bazei de date
     */
    public void updatePatient(Patient p) throws SQLException {
        patientDB.updatePatient(p);
    }

    /**
     * Șterge un pacient după identificator.
     *
     * @param id identificatorul pacientului
     * @throws SQLException dacă apare o eroare la nivelul bazei de date
     */
    public void deletePatient(int id) throws SQLException {
        patientDB.deletePatient(id);
    }

    /**
     * Caută pacienți după nume sau CNP.
     *
     * @param text textul după care se face căutarea
     * @return lista pacienților care corespund criteriului de căutare
     * @throws SQLException dacă apare o eroare la nivelul bazei de date
     */
    public List<Patient> searchPatients(String text) throws SQLException {
        if (text == null || text.isBlank()) {
            return getAllPatients();
        }
        return patientDB.searchPatientsByNameOrCnp(text);
    }
}
