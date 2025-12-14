package ro.cabinet.model;
import java.time.LocalDateTime;

/**
 * Reprezintă o programare medicală asociată unui pacient.
 * <p>
 * Clasa conține informații despre data și ora programării,
 * motivul acesteia și starea curentă a programării.
 * </p>
 */
public class Appointment {
    /**
     * Identificatorul unic al programării.
     */
    private int id;

    /**
     * Identificatorul pacientului asociat programării.
     */
    private int patientId;

    /**
     * Data și ora la care este programată consultația.
     */
    private LocalDateTime appointmentDateTime;

    /**
     * Motivul programării medicale.
     */
    private String reason;

    /**
     * Starea programării.
     * Valori posibile: {@code "PROGRAMAT"}, {@code "ANULAT"}.
     */
    private String status;

    /**
     * Constructor implicit.
     * Creează o programare fără inițializarea câmpurilor.
     */
    public Appointment() {
    }

    /**
     * Creează o programare cu toate câmpurile specificate.
     *
     * @param id identificatorul programării
     * @param patientId identificatorul pacientului
     * @param appointmentDateTime data și ora programării
     * @param reason motivul programării
     * @param status starea programării
     */
    public Appointment(int id, int patientId, LocalDateTime appointmentDateTime,
                       String reason, String status) {
        this.id = id;
        this.patientId = patientId;
        this.appointmentDateTime = appointmentDateTime;
        this.reason = reason;
        this.status = status;
    }

    /**
            * Creează o programare fără identificator (utilizată la inserare în baza de date).
            *
            * @param patientId identificatorul pacientului
     * @param appointmentDateTime data și ora programării
     * @param reason motivul programării
     * @param status starea programării
     */
    public Appointment(int patientId, LocalDateTime appointmentDateTime,
                       String reason, String status) {
        this.patientId = patientId;
        this.appointmentDateTime = appointmentDateTime;
        this.reason = reason;
        this.status = status;
    }

    /**
     * Returnează identificatorul programării.
     *
     * @return id-ul programării
     */
    public int getId() {
        return id;
    }

    /**
     * Returnează identificatorul pacientului asociat programării.
     *
     * @return id-ul pacientului
     */
    public int getPatientId() {
        return patientId;
    }

    /**
     * Returnează data și ora programării.
     *
     * @return data și ora programării
     */
    public LocalDateTime getAppointmentDateTime() {
        return appointmentDateTime;
    }

    /**
     * Returnează motivul programării.
     *
     * @return motivul programării
     */
    public String getReason() {
        return reason;
    }

    /**
     * Returnează starea programării.
     *
     * @return starea programării
     */
    public String getStatus() {
        return status;
    }

    /**
     * Setează identificatorul programării.
     *
     * @param id noul identificator al programării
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
     * Setează data și ora programării.
     *
     * @param appointmentDateTime noua dată și oră a programării
     */
    public void setAppointmentDateTime(LocalDateTime appointmentDateTime) {
        this.appointmentDateTime = appointmentDateTime;
    }

    /**
     * Setează motivul programării.
     *
     * @param reason noul motiv al programării
     */
    public void setReason(String reason) {
        this.reason = reason;
    }

    /**
     * Setează starea programării.
     *
     * @param status noua stare a programării
     */
    public void setStatus(String status) {
        this.status = status;
    }
}
