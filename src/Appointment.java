public class Appointment {
    private final Patient patient;
    private final Doctor doctor;
    private final AppointmentDetails details;

    public Appointment(Patient patient, Doctor doctor, String date, String time, String room) {
        this.patient = patient;
        this.doctor = doctor;
        this.details = new AppointmentDetails(date, time, room);
    }

    public void displayInfo() {
        System.out.println("Appointment: " + patient.shortLabel() + " with " + doctor.shortLabel());
        System.out.println("  Patient: " + patient);
        System.out.println("  Doctor:  " + doctor);
        System.out.println("  " + details);
    }
}
