import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int n = Integer.parseInt(input.nextLine());
        Employee[] arr = new Employee[n];
        for (int i = 0; i < n; i++) {
            // Đọc nguyên 1 dòng thông tin
            String line = input.nextLine();
            
            // Cắt chuỗi theo dấu ngoặc kép
            String[] parts = line.split("\"");
            
            // Lấy loại nhân viên (Cắt bỏ khoảng trắng thừa ở 2 đầu bằng hàm trim())
            String type = parts[0].trim(); 
            // Lấy tên nhân viên
            String name = parts[1]; 
            
            // Lấy phần chứa các con số: " 1500 200 50" -> Cắt hết khoảng trắng thừa rồi tách theo dấu cách
            String[] numbers = parts[2].trim().split(" ");

            // Khởi tạo đối tượng dựa trên loại nhân viên
            if (type.equals("F")) {
                double baseSalary = Double.parseDouble(numbers[0]);
                double bonus = Double.parseDouble(numbers[1]);
                double penalty = Double.parseDouble(numbers[2]);
                arr[i] = new FullTimeEmployee(name, baseSalary, bonus, penalty);
                
            } else if (type.equals("P")) {
                double workingHours = Double.parseDouble(numbers[0]);
                double hourlyRate = Double.parseDouble(numbers[1]);
                arr[i] = new PartTimeEmployee(name, workingHours, hourlyRate);
            }
        }

        // In kết quả
        for (Employee emp : arr) {
            String typeStr = (emp instanceof FullTimeEmployee) ? "Full-time" : "Part-time";
            System.out.println(emp.getName() + " - " + typeStr + " - " + emp.salary());
        }

        input.close();
    }
}