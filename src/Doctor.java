public class Doctor extends Person {
    private String specialization;
    private double salary;

    public Doctor() {
        super();
        specialization = "Not assigned";
    }

    public Doctor(String name, int age, String specialization, double salary) {
        super(name, age);
        this.specialization = isValidText(specialization) ? specialization : "Not assigned";
        this.salary = isValidMoney(salary) ? salary : 0;
    }

    public String getSpecialization() { return specialization; }
    public double getSalary() { return salary; }

    public boolean setSpecialization(String specialization) {
        if (!isValidText(specialization)) return false;
        this.specialization = specialization;
        return true;
    }

    public boolean setSalary(double salary) {
        if (!isValidMoney(salary)) return false;
        this.salary = salary;
        return true;
    }

    private boolean isValidText(String value) {
        return value != null && !value.isBlank();
    }

    private boolean isValidMoney(double value) {
        return Double.isFinite(value) && value >= 0;
    }

    // Package-private helper, used by Department
    String shortLabel() {
        return "Dr. " + getName() + " (ID " + id + ", " + specialization + ")";
    }

    @Override
    public void displayInfo() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        return "Doctor [ID: " + id + ", Name: " + getName() + ", Age: " + getAge()
                + ", Specialization: " + specialization + ", Salary: " + salary + "]";
    }
}