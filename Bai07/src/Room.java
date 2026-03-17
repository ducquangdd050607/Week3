public abstract class Room {
    private int price;
    private int nights;

    public Room(int price, int nights) {
        this.price = price;
        this.nights = nights;
    }

    public int getPrice() {
        return price;
    }

    public int getNights() {
        return nights;
    }
    public abstract int totalPrice();
}
