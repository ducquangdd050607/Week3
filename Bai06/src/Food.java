import java.time.LocalDate;
public class Food extends Product {
    private LocalDate expirationDate;

    public Food(String name, double price, String datetime) {
        super(name, price);
        this.expirationDate = LocalDate.parse(datetime);
    }

    public double getFinalPrice() {
        LocalDate nowdate = LocalDate.now();
        LocalDate nextweek = nowdate.plusWeeks(1);
        if ((nextweek.isBefore(expirationDate)) || (nextweek.isEqual(expirationDate)))
            return super.getPrice();
        else return super.getPrice()*0.8;
    }
}
