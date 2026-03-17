public class FishRobot extends Robot implements Swimmable, ElectronicDevice {
    public FishRobot(int id, String modelName) {
        super(id, modelName);
    }

    public void performanceTask() {
        System.out.println(super.getModelName() + "performing main task");
    }

    public void swim() {
        System.out.println(super.getModelName() + "swimming");
    }

    public void turnOn() {}
}
