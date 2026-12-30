public class Patient extends Person implements Billable {
    private String diagnosis;
    private double outstandingBalance;

    public Patient() {
        super();
        diagnosis = "Not assigned";
    }

    public Patient(String name, int age, String diagnosis, double balance) {
        super(name, age);
        this.diagnosis = isValidText(diagnosis) ? diagnosis : "Not assigned";
        this.outstandingBalance = isValidMoney(balance) ? balance : 0;
    }

    public String getDiagnosis() { return diagnosis; }
    public double getOutstandingBalance() { return outstandingBalance; }

    public boolean setDiagnosis(String diagnosis) {
        if (!isValidText(diagnosis)) return false;
        this.diagnosis = diagnosis;
        return true;
    }

    @Override
    public boolean addCharge(double amount) {
        if (!isValidAmount(amount) || !Double.isFinite(outstandingBalance + amount)) return false;
        outstandingBalance += amount;
        return true;
    }

    @Override
    public boolean payBill(double amount) {
        if (!isValidAmount(amount) || amount > outstandingBalance) return false;
        outstandingBalance -= amount;
        return true;
    }

    private boolean isValidText(String value) {
        return value != null && !value.isBlank();
    }

    private boolean isValidMoney(double value) {
        return Double.isFinite(value) && value >= 0;
    }

    private boolean isValidAmount(double value) {
        return isValidMoney(value) && value > 0;
    }

    @Override
    public void displayInfo() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        // id is protected in Person; name and age come through public getters
        return "Patient [ID: " + id + ", Name: " + getName() + ", Age: " + getAge()
                + ", Diagnosis: " + diagnosis + ", Balance: " + outstandingBalance + "]";
    }
}