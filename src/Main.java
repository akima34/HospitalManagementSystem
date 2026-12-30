import java.util.Locale;
import java.util.Scanner;

public class Main {
    private static final Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        Patient[] patients = {
                new Patient("Aigerim Sadykova", 29, "Migraine", 5000),
                new Patient("Daniyar Omarov", 45, "Hypertension", 12000),
                new Patient() // no-argument constructor
        };
        patients[2].setName("Madina Kim");
        patients[2].setAge(8);
        patients[2].setDiagnosis("Asthma");

        Doctor[] doctors = {
                new Doctor("Arman Bekov", 41, "Neurology", 650000),
                new Doctor("Elena Petrova", 38, "Cardiology", 700000),
                new Doctor() // no-argument constructor
        };
        doctors[2].setName("Timur Akhmetov");
        doctors[2].setAge(50);
        doctors[2].setSpecialization("Pediatrics");
        doctors[2].setSalary(600000);

        Department[] departments = {
                new Department("Internal Medicine", new Doctor[]{doctors[0], doctors[1]}),
                new Department("Children's Health", new Doctor[]{doctors[2]})
        };
        Appointment[] appointments = {
                new Appointment(patients[0], doctors[0], "2027-01-11", "09:00", "101"),
                new Appointment(patients[1], doctors[1], "2027-01-11", "10:30", "205"),
                new Appointment(patients[2], doctors[2], "2027-01-12", "14:00", "310")
        };
        Person[] people = {patients[0], patients[1], patients[2], doctors[0], doctors[1], doctors[2]};

        while (true) {
            System.out.println("\n1 Patients | 2 Doctors | 3 Departments | 4 Appointments | 5 Find person\n"
                    + "6 Add charge | 7 Pay bill | 8 Update specialization | 0 Exit");
            String line = readLine("Choice: ");
            if (line == null) return;
            switch (line.trim()) {
                case "1" -> { for (Patient p : patients) p.displayInfo(); }
                case "2" -> { for (Doctor d : doctors) d.displayInfo(); }
                case "3" -> { for (Department d : departments) d.displayInfo(); }
                case "4" -> { for (Appointment a : appointments) a.displayInfo(); }
                case "5" -> {
                    Person person = findById(people);
                    if (person != null) person.displayInfo(); // overridden method runs
                }
                case "6" -> changeBalance(people, true);
                case "7" -> changeBalance(people, false);
                case "8" -> updateSpecialization(people);
                case "0" -> {
                    System.out.println("Goodbye!");
                    return;
                }
                default -> System.out.println("Error: invalid menu option.");
            }
        }
    }

    private static String readLine(String prompt) {
        System.out.print(prompt);
        return input.hasNextLine() ? input.nextLine() : null;
    }

    private static Person findById(Person[] people) {
        String line = readLine("ID: ");
        Scanner check = new Scanner(line == null ? "" : line.trim());
        if (check.hasNextInt()) {
            int id = check.nextInt();
            for (Person p : people) {
                if (p.getId() == id && !check.hasNext()) return p;
            }
        }
        System.out.println("Error: no person with that ID.");
        return null;
    }

    private static void changeBalance(Person[] people, boolean charge) {
        Person person = findById(people);
        if (person == null) return;
        if (!(person instanceof Patient patient)) {
            System.out.println("Error: that ID is not a patient.");
            return;
        }
        String line = readLine("Amount: ");
        Scanner check = new Scanner(line == null ? "" : line.trim()).useLocale(Locale.US);
        if (!check.hasNextDouble()) {
            System.out.println("Error: amount must be a number.");
            return;
        }
        double amount = check.nextDouble();
        boolean done = !check.hasNext()
                && (charge ? patient.addCharge(amount) : patient.payBill(amount));
        System.out.println((done ? "Success." : "Error: amount rejected.")
                + " Balance: " + patient.getOutstandingBalance());
    }

    private static void updateSpecialization(Person[] people) {
        Person person = findById(people);
        if (person == null) return;
        if (!(person instanceof Doctor doctor)) {
            System.out.println("Error: that ID is not a doctor.");
            return;
        }
        boolean done = doctor.setSpecialization(readLine("New specialization: "));
        System.out.println(done ? "Success: specialization updated." : "Error: cannot be blank.");
    }
}