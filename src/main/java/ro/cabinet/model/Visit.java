package ro.cabinet.model;
import java.time.LocalDateTime;

/**
 * Reprezintă o vizită medicală efectuată de un pacient.
 * <p>
 * Clasa conține informații despre data vizitei, diagnosticul
 * stabilit și observațiile medicului.
 * </p>
 */
public class Visit {
    /**
     * Identificatorul unic al vizitei.
     */
    private int id;

    /**
     * Identificatorul pacientului asociat vizitei.
     */
    private int patientId;

    /**
     * Data și ora la care a avut loc vizita medicală.
     */
    private LocalDateTime visitDateTime;

    /**
     * Diagnosticul stabilit în urma vizitei.
     */
    private String diagnosis;

    /**
     * Observații suplimentare ale medicului.
     */
    private String notes;


    /**
     * Constructor implicit.
     * Creează o vizită fără inițializarea câmpurilor.
     */
    public Visit() {
    }

    /**
     * Creează o vizită cu toate câmpurile specificate.
     *
     * @param id identificatorul vizitei
     * @param patientId identificatorul pacientului
     * @param visitDateTime data și ora vizitei
     * @param diagnosis diagnosticul stabilit
     * @param notes observații suplimentare
     */
    public Visit(int id, int patientId, LocalDateTime visitDateTime, String diagnosis, String notes) {
        this.id = id;
        this.patientId = patientId;
        this.visitDateTime = visitDateTime;
        this.diagnosis = diagnosis;
        this.notes = notes;
    }

    /**
     * Creează o vizită fără identificator (utilizată la inserarea în baza de date).
     *
     * @param patientId identificatorul pacientului
     * @param visitDateTime data și ora vizitei
     * @param diagnosis diagnosticul stabilit
     * @param notes observații suplimentare
     */
    public Visit(int patientId, LocalDateTime visitDateTime, String diagnosis, String notes) {
        this.patientId = patientId;
        this.visitDateTime = visitDateTime;
        this.diagnosis = diagnosis;
        this.notes = notes;
    }

    /**
     * Returnează identificatorul vizitei.
     *
     * @return id-ul vizitei
     */
    public int getId() {
        return id;
    }

    /**
     * Returnează identificatorul pacientului asociat vizitei.
     *
     * @return id-ul pacientului
     */
    public int getPatientId() {
        return patientId;
    }

    /**
     * Returnează data și ora vizitei medicale.
     *
     * @return data și ora vizitei
     */
    public LocalDateTime getVisitDateTime() {
        return visitDateTime;
    }


    /**
     * Returnează diagnosticul stabilit în urma vizitei.
     *
     * @return diagnosticul
     */
    public String getDiagnosis() {
        return diagnosis;
    }

    /**
     * Returnează observațiile suplimentare ale medicului.
     *
     * @return observațiile
     */
    public String getNotes() {
        return notes;
    }

    /**
     * Setează identificatorul vizitei.
     *
     * @param id noul identificator al vizitei
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Setează identificatorul pacientului.
     *
     * @param patientId noul identificator al pacientului
     */
    public void setPatientId(int patientId) {
        this.patientId = patientId;
    }

    /**
     * Setează data și ora vizitei.
     *
     * @param visitDateTime noua dată și oră a vizitei
     */
    public void setVisitDateTime(LocalDateTime visitDateTime) {
        this.visitDateTime = visitDateTime;
    }

    /**
     * Setează diagnosticul stabilit.
     *
     * @param diagnosis noul diagnostic
     */
    public void setDiagnosis(String diagnosis) {
        this.diagnosis = diagnosis;
    }

    /**
     * Setează observațiile suplimentare.
     *
     * @param notes noile observații
     */
    public void setNotes(String notes) {
        this.notes = notes;
    }
}
