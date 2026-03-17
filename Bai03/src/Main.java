public class Main {
    public static void main(String[] args) {
        MathUtils m = new AdvancedMath();
        System.out.println(m.sum(5, 5));
        // System.out.println(m.sum(5.5, 5.5)); --> Báo lỗi
        
        // Giải thích: khi compile, compiler sẽ nhìn vào kiểu class được khai báo ở biến để kiểm tra xem có các thuộc tính/phương thức phù hợp với các câu lệnh của mình hay không, ở đây khi kiểm tra class MathUtils không có phương thức sum(double, double) nên code sẽ không chạy

        // Còn ở dòng lệnh sum(int, int), khi compiler chạy nó thấy vx có phương thức này ở MathUtils nên code vẫn chạy, tuy nhiên khi chương trình thực sự chạy (runtime), phương thức sum(int, int) đã bị ghi đè (override) ở class AdvancedMath, nên JVM sẽ lấy phương thức ở class được gọi ở tham trị để chạy code --> Liên kết động (Dynamic binding)

        // Tóm lại, khi khai báo "Class_A x = new Class_B()" thì lúc biên dịch, compiler sẽ nhìn vào kiểu tham chiếu là Class_A để kiểm tra lỗi cú pháp và xem các thuộc tính/phương thức có tồn tại không. Còn lúc chạy thực tế (Runtime), JVM sẽ tìm đến đối tượng thực tế (Actual Object Type) là Class_B để lấy thuộc tính/phương thức (có thể đã bị ghi đè (Override)) ra để chạy --> Liên kết động (Dynamic Binding).
    }
}