import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String line = input.nextLine();
        String[] arr = line.split(" ");

        // Luôn nhớ không dùng == mà phải dùng equals() để so sánh nội dung chuỗi (object content)
        if (arr[0].equals("S")) {
            int nights = Integer.parseInt(arr[1]);
            Room s = new Standard(nights);
            System.out.print(s.totalPrice());
        }
        else if (arr[0].equals("V")) {
            int nights = Integer.parseInt(arr[1]);
            Room s = new Vip(nights);
            System.out.print(s.totalPrice());
        }

        input.close();
    }
}