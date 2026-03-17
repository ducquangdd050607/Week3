public class Vip extends Room {
    public Vip(int nights) {
        super(2000000, nights);
    }

    public int totalPrice() {
        return super.getPrice()*super.getNights();
    }
}
