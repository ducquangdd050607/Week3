public abstract class Robot {
    private int id;
    private String modelName;
    private int batteryLevel;

    public Robot(int id, String modelName) {
        this.id = id;
        this.modelName = modelName;
        // this.batteryLevel = 0;
    }

    public String getModelName() {
        return modelName;
    }

    public void chargeBattery() {
        this.batteryLevel = 100;
    }

    public final void showIdentity() {
        System.out.println(this.id);
        System.out.println(this.modelName);
    }

    public abstract void performanceTask();
}
