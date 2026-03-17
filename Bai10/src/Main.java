import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = Integer.parseInt(input.nextLine());
        Employee[] ArrayList = new Employee[n];
        for (int i = 0; i < n; i++) {
            String line = input.nextLine();
            String[] arr = line.split(" ");
            String name = arr[1];
            double baseSalary = Integer.parseInt(arr[2]);

            if (arr[0].equals("E")) {
                ArrayList[i] = new Employee(name, baseSalary);
            }

            else if (arr[0].equals("D")) {
                int overtimeHours = Integer.parseInt(arr[3]);
                ArrayList[i] = new Developer(name, baseSalary, overtimeHours);
            }

            else if (arr[0].equals("T")) {
                int bugsFound = Integer.parseInt(arr[3]);
                ArrayList[i] = new Tester(name, baseSalary, bugsFound);
            }
        }
        for (Employee e: ArrayList) {
            if (e instanceof Developer) {
                Developer d = (Developer) e;
                System.out.println(d.getName() + " - Bonus: " + d.calculateBonus());
                d.AWS();
                System.out.print("\n");
            }

            else if (e instanceof Tester) {
                Tester d = (Tester) e;
                System.out.println(d.getName() + " - Bonus: " + d.calculateBonus());
                d.Test();
                System.out.print("\n");
            }

            else {
                System.out.println(e.getName() + " - Bonus: " + e.calculateBonus());
                System.out.print("\n");
            }
        }
        input.close();
    }    
}