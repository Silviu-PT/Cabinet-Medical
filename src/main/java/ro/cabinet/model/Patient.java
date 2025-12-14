package ro.cabinet.model;
/**
 * Reprezintă un pacient din cadrul cabinetului medical.
 * <p>
 * Clasa conține datele de identificare și informațiile medicale
 * de bază asociate unui pacient.
 * </p>
 */
public class Patient {

    /**
     * Identificatorul unic al pacientului.
     */
    private int id;

    /**
     * Numele complet al pacientului.
     */
    private String name;

    /**
     * Codul Numeric Personal (CNP) al pacientului.
     */
    private String cnp;

    /**
     * Numărul de telefon al pacientului.
     */
    private String phone;

    /**
     * Diagnosticul curent al pacientului.
     */
    private String currentDiagnosis;

    /**
     * Constructor implicit.
     * Creează un pacient fără inițializarea câmpurilor.
     */
    public Patient() {
    }

    /**
     * Creează un pacient cu toate câmpurile specificate.
     *
     * @param id identificatorul pacientului
     * @param name numele pacientului
     * @param cnp codul numeric personal
     * @param phone numărul de telefon
     * @param currentDiagnosis diagnosticul curent
     */
    public Patient(int id, String name, String cnp, String phone, String currentDiagnosis) {
        this.id = id;
        this.name = name;
        this.cnp = cnp;
        this.phone = phone;
        this.currentDiagnosis = currentDiagnosis;
    }


    /**
     * Creează un pacient fără identificator (utilizat la inserarea în baza de date).
     *
     * @param name numele pacientului
     * @param cnp codul numeric personal
     * @param phone numărul de telefon
     * @param currentDiagnosis diagnosticul curent
     */
    public Patient(String name, String cnp, String phone, String currentDiagnosis) {
        this.name = name;
        this.cnp = cnp;
        this.phone = phone;
        this.currentDiagnosis = currentDiagnosis;
    }

    /**
     * Returnează identificatorul pacientului.
     *
     * @return id-ul pacientului
     */
    public int getId() {
        return id;
    }

    /**
     * Setează identificatorul pacientului.
     *
     * @param id noul identificator al pacientului
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Returnează numele pacientului.
     *
     * @return numele pacientului
     */
    public String getName() {
        return name;
    }

    /**
     * Setează numele pacientului.
     *
     * @param name noul nume al pacientului
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Returnează codul numeric personal (CNP).
     *
     * @return CNP-ul pacientului
     */
    public String getCnp() {
        return cnp;
    }

    /**
     * Setează codul numeric personal (CNP).
     *
     * @param cnp noul CNP al pacientului
     */
    public void setCnp(String cnp) {
        this.cnp = cnp;
    }

    /**
     * Returnează numărul de telefon al pacientului.
     *
     * @return numărul de telefon
     */
    public String getPhone() {
        return phone;
    }

    /**
     * Setează numărul de telefon al pacientului.
     *
     * @param phone noul număr de telefon
     */
    public void setPhone(String phone) {
        this.phone = phone;
    }

    /**
     * Returnează diagnosticul curent al pacientului.
     *
     * @return diagnosticul curent
     */
    public String getCurrentDiagnosis() {
        return currentDiagnosis;
    }

    /**
     * Setează diagnosticul curent al pacientului.
     *
     * @param currentDiagnosis noul diagnostic
     */
    public void setCurrentDiagnosis(String currentDiagnosis) {
        this.currentDiagnosis = currentDiagnosis;
    }

    /**
     * Returnează o reprezentare sub formă de text a obiectului {@code Patient}.
     *
     * @return reprezentarea textuală a pacientului
     */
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
