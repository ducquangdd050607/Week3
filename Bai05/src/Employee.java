public abstract class Employee {
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String a) {
        this.name = a;
    }

    public abstract double salary();
}
