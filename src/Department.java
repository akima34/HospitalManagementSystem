public class Department {
    private final String name;
    private final Doctor[] doctors;

    public Department(String name, Doctor[] doctors) {
        this.name = name == null || name.isBlank() ? "Not assigned" : name;
        // Copies the array only; the Doctor objects are shared (aggregation)
        this.doctors = doctors == null ? new Doctor[0] : doctors.clone();
    }

    public void displayInfo() {
        System.out.println("Department: " + name);
        for (Doctor doctor : doctors) {
            if (doctor != null) System.out.println("  " + doctor.shortLabel());
        }
    }
}