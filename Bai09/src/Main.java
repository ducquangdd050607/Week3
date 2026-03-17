import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        double totalPrice = 0;

        Scanner input = new Scanner(System.in);
        int n = Integer.parseInt(input.nextLine());

        IPayable[] payableList = new IPayable[n];
        for (int i = 0; i < n; i++) {
            String line = input.nextLine();
            String[] arr = line.split(" ");

            if (arr[0].equals("S")) {
                String id = arr[1];
                String name = arr[2];
                int workingHours = Integer.parseInt(arr[3]);
                double hourlyRate = Double.parseDouble(arr[4]);

                payableList[i] = new PartTimeStaff(id, name, workingHours, hourlyRate);
            }

            else if (arr[0].equals("I")) {
                String itemName = arr[1];
                int quantity = Integer.parseInt(arr[2]);
                Double pricePerItem = Double.parseDouble(arr[3]);

                payableList[i] = new Invoice(itemName, quantity, pricePerItem);
            }
        }

        for (IPayable i: payableList) {
            if (i instanceof PartTimeStaff) {
                PartTimeStaff p = (PartTimeStaff) i;
                System.out.println("PartTimeStaff " + p.getName() + " - Payment: " + p.getPaymentAmount());
                totalPrice += p.getPaymentAmount();
                System.out.print("\n");
            }
            else if (i instanceof Invoice) {
                Invoice a = (Invoice) i;
                System.out.println("Invoice " + a.getItemName() + " - Payment: " + a.getPaymentAmount());
                totalPrice += a.getPaymentAmount();
                System.out.print("\n");
            }
        }
        System.out.println("Total Payment = " + totalPrice);

        input.close();
    }
}