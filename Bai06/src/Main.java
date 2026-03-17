import java.util.Scanner;;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int n = Integer.parseInt(input.nextLine());
        Product[] arr = new Product[n];

        for (int i = 0; i < n; i ++) {
            String line = input.nextLine();
            String[] parts = line.split("\"");

            String typeProduct = parts[0].trim();
            String name = parts[1];
            String[] numbers = parts[2].trim().split(" ");

            if (typeProduct.equals("E")) {
                double price = Double.parseDouble(numbers[0]);
                double maintenance = Double.parseDouble(numbers[1]);

                arr[i] = new Electronics(name, price, maintenance);
            }
            else if (typeProduct.equals("F")) {
                double price = Double.parseDouble(numbers[0]);
                String expirationDate = numbers[1];

                arr[i] = new Food(name, price, expirationDate);
            }
        }

        double totalPrice = 0;
        for (Product p : arr) {
            String type;
            if (p instanceof Electronics) type = "Electronics";
            else type = "Food";
            System.out.println(p.getName() + " - " + type + " - " + p.getFinalPrice());
            totalPrice += p.getFinalPrice();
        }

        System.out.println("Total = " + totalPrice);

        input.close();
    }
}