package ro.cabinet.model;
import java.time.LocalDateTime;

public class Visit {
    private int id;
    private int patientId;
    private LocalDateTime visitDateTime;
    private String diagnosis;
    private String notes;

    public Visit() {
    }

    public Visit(int id, int patientId, LocalDateTime visitDateTime, String diagnosis, String notes) {
        this.id = id;
        this.patientId = patientId;
        this.visitDateTime = visitDateTime;
        this.diagnosis = diagnosis;
        this.notes = notes;
    }

    public Visit(int patientId, LocalDateTime visitDateTime, String diagnosis, String notes) {
        this.patientId = patientId;
        this.visitDateTime = visitDateTime;
        this.diagnosis = diagnosis;
        this.notes = notes;
    }

    public int getId() {
        return id;
    }

    public int getPatientId() {
        return patientId;
    }

    public LocalDateTime getVisitDateTime() {
        return visitDateTime;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public String getNotes() {
        return notes;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setPatientId(int patientId) {
        this.patientId = patientId;
    }

    public void setVisitDateTime(LocalDateTime visitDateTime) {
        this.visitDateTime = visitDateTime;
    }

    public void setDiagnosis(String diagnosis) {
        this.diagnosis = diagnosis;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}
