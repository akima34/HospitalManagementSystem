public class Appointment {
    private final Patient patient;
    private final Doctor doctor;
    private final AppointmentDetails details;

    public Appointment(Patient patient, Doctor doctor, String date, String time, String room) {
        this.patient = patient;
        this.doctor = doctor;
        this.details = new AppointmentDetails(date, time, room); // composition
    }

    public void displayInfo() {
        System.out.println("Appointment: " + details);
        System.out.println("  " + (patient == null ? "Patient: Not assigned" : patient));
        System.out.println("  " + (doctor == null ? "Doctor: Not assigned" : doctor));
    }
}