import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = Integer.parseInt(input.nextLine());
        Robot[] robot = new Robot[n];
        for (int i = 0; i < n; i++) {
            String line = input.nextLine();
            String[] arr = line.split(" ");
            int id = Integer.parseInt(arr[1]);
            String modelName = arr[2];

            if (arr[0].equals("DR")) {
                robot[i] = new DroneRobot(id, modelName);
                robot[i].performanceTask();
                // Gọi fly() ở đây sẽ báo lỗi, vì Robot không có phương thức fly(), phải DownCasting xuống
                // Kiểm tra instanceof trước mới cho ép kiểu

                if (robot[i] instanceof DroneRobot) {
                    DroneRobot droneRobot = (DroneRobot) robot[i];
                    // DownCasting xuống interface ngay ở đây để compile không dính lỗi
                    if (droneRobot instanceof Flyable) ((Flyable) droneRobot).fly();
                    if (droneRobot instanceof Swimmable) ((Swimmable) droneRobot).swim();
                    if (droneRobot instanceof GPS) ((GPS) droneRobot).getCoordinates();
                }
            }

            else if (arr[0].equals("FR")) {
                robot[i] = new FishRobot(id, modelName);
                robot[i].performanceTask();

                if (robot[i] instanceof FishRobot) {
                    FishRobot fishRobot = (FishRobot) robot[i];
                    if (fishRobot instanceof Flyable) ((Flyable) fishRobot).fly();
                    if (fishRobot instanceof Swimmable) ((Swimmable) fishRobot).swim();
                    if (fishRobot instanceof GPS) ((GPS) fishRobot).getCoordinates();
                }
            }

            else if (arr[0].equals("AR")) {
                robot[i] = new AmphibiousRobot(id, modelName);
                robot[i].performanceTask();

                if (robot[i] instanceof AmphibiousRobot) {
                    AmphibiousRobot amphibiousRobot = (AmphibiousRobot) robot[i];
                    if (amphibiousRobot instanceof Flyable) ((Flyable) amphibiousRobot).fly();
                    if (amphibiousRobot instanceof Swimmable) ((Swimmable) amphibiousRobot).swim();
                    if (amphibiousRobot instanceof GPS) ((GPS) amphibiousRobot).getCoordinates();
                }
            }
        }
        input.close();
    }
}