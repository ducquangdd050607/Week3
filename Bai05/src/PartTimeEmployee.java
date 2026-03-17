public class PartTimeEmployee extends Employee {
    private double workingHours;
    private double hourlyRate;

    public PartTimeEmployee(String name, double workingHours, double hourlyRate) {
        super.setName(name);
        this.workingHours = workingHours;
        this.hourlyRate = hourlyRate;
    }

    public double salary() {
        return workingHours * hourlyRate;
    }
}