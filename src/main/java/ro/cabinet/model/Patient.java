package ro.cabinet.model;

public class Patient {
    private int id;
    private String name;
    private String cnp;
    private String phone;
    private String currentDiagnosis;

    public Patient() {
    }

    public Patient(int id, String name, String cnp, String phone, String currentDiagnosis) {
        this.id = id;
        this.name = name;
        this.cnp = cnp;
        this.phone = phone;
        this.currentDiagnosis = currentDiagnosis;
    }

    public Patient(String name, String cnp, String phone, String currentDiagnosis) {
        this.name = name;
        this.cnp = cnp;
        this.phone = phone;
        this.currentDiagnosis = currentDiagnosis;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCnp() {
        return cnp;
    }

    public void setCnp(String cnp) {
        this.cnp = cnp;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getCurrentDiagnosis() {
        return currentDiagnosis;
    }

    public void setCurrentDiagnosis(String currentDiagnosis) {
        this.currentDiagnosis = currentDiagnosis;
    }

    @Override
    public String toString() {
        return "Patient{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", cnp='" + cnp + '\'' +
                ", phone='" + phone + '\'' +
                ", currentDiagnosis='" + currentDiagnosis + '\'' +
                '}';
    }
}
