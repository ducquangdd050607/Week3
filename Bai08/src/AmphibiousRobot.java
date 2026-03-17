public class AmphibiousRobot extends Robot implements Swimmable, Flyable, GPS, ElectronicDevice {
    public AmphibiousRobot(int id, String modelName) {
        super(id, modelName);
    }

    public void performanceTask() {
        System.out.println(super.getModelName() + "performing main task");
    }

    public void swim() {
        System.out.println(super.getModelName() + "swimming");
    }

    public void fly() {
        System.out.println(super.getModelName() + "flying");
    }

    public void getCoordinates() {
        System.out.println(super.getModelName() + "getting coordinates");
    }

    public void turnOn() {}
}
