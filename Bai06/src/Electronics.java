public class Electronics extends Product {
    private double maintenance;

    public Electronics(String name, double price, double maintenance) {
        super(name, price);
        this.maintenance = maintenance;
    }

    public double getFinalPrice() {
        return super.getPrice()*1.1 + maintenance;
    }
}
