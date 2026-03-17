// Không extends được nhiều hơn 1 class
public class DroneRobot extends Robot implements Flyable, GPS, ElectronicDevice {
    // Khi implements thêm interface ElectronicDevice thì ta cần phải override tiếp phương thức turnOn()
    public DroneRobot(int id, String modelName) {
        super(id, modelName);
    }

    public void performanceTask() {
        System.out.println(super.getModelName() + "performing main task");
    }

    public void fly() {
        System.out.println(super.getModelName() + "flying");
    }

    public void getCoordinates() {
        System.out.println(super.getModelName() + "getting coordinates");
    }

    public void turnOn() {}
}
