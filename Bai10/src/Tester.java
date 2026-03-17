public class Tester extends Employee {
    private int bugsFound;

    public Tester(String name, double baseSalary, int bugsFound) {
        super(name, baseSalary);
        this.bugsFound = bugsFound;
    }

    @Override
    public double calculateBonus() {
        return super.getBaseSalary()*0.1 + (bugsFound * 50000);
    }

    public void Test() {
        System.out.println("Tang tool Test");
    }
}
