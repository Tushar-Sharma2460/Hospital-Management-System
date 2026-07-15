package Model;

public class Appontment {
    private Patient patient;
    private Doctor doctor;
    private String date;

    public Appontment(Patient patient, Doctor doctor, String date) {
        this.patient = patient;
        this.doctor = doctor;
        this.date = date;
    }

    public String toString() {
        return "Appointment:[Patient:" + patient + ",Doctor: " + doctor + ",Date+" + date;
    }
}
