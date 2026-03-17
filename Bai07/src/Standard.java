public class Standard extends Room {
    public Standard(int nights) {
        super(500000, nights);
    }

    public int totalPrice() {
        if (super.getNights() > 3) return (int) (super.getPrice()*super.getNights()*0.95);
        else return super.getPrice()*super.getNights();
    }
}
