package ro.cabinet.model;
import java.time.LocalDateTime;

public class Appointment {
    private int id;
    private int patientId;
    private LocalDateTime appointmentDateTime;
    private String reason;
    private String status; //  "PROGRAMAT" ,  "ANULAT"

    public Appointment() {
    }

    public Appointment(int id, int patientId, LocalDateTime appointmentDateTime,
                       String reason, String status) {
        this.id = id;
        this.patientId = patientId;
        this.appointmentDateTime = appointmentDateTime;
        this.reason = reason;
        this.status = status;
    }

    public Appointment(int patientId, LocalDateTime appointmentDateTime,
                       String reason, String status) {
        this.patientId = patientId;
        this.appointmentDateTime = appointmentDateTime;
        this.reason = reason;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public int getPatientId() {
        return patientId;
    }

    public LocalDateTime getAppointmentDateTime() {
        return appointmentDateTime;
    }

    public String getReason() {
        return reason;
    }

    public String getStatus() {
        return status;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setPatientId(int patientId) {
        this.patientId = patientId;
    }

    public void setAppointmentDateTime(LocalDateTime appointmentDateTime) {
        this.appointmentDateTime = appointmentDateTime;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
