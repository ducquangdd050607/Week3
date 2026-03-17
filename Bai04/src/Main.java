public class Main {
    public static void main(String[] args) {
        // Bước 1: Upcasting (An toàn)
        Animal a = new Dog(); // Dog kế thừa Animal (lấy từ Bài 2)

        // Bước 2: Downcasting (Rủi ro) - Hãy viết dòng này:
        if (a instanceof Cat) {
            Cat c = (Cat) a;
            // Bước 3: Gọi hàm
            c.makeSound();
        }
        else System.out.println("Day khong phai la Meo!");

        // Lỗi ClassCastException: Lỗi này xảy ra nếu ta cố gắng downcasting 1 biến tham chiếu, nhưng đối tượng thực tế của nó lại không thuộc đến kiểu dữ liệu ta muốn ép đó.

        // Đối với trường hợp trên ta giải thích như sau: Khi ta khởi tạo "Animal a = new Dog()" và compile, lúc này compiler sẽ hiểu là a là 1 Animal, và Animal downcasts xuống Cat là hoàn toàn hợp lệ (vì compiler xét tham chiếu). Tuy nhiên, lúc chạy thực tế (runtime), JVM khi đọc đến sẽ phát hiện đối tượng thực tế mà a đang trỏ tới là class Dog (vì JVM xét actual object), và Dog thì không downcasts xuống Cat được, nên chương trình sẽ báo lại lỗi ClassCastException như trên

        // Cách để tránh các lỗi như này trong thực tế là ta sẽ phải xét xem 1 object có hợp lệ với class ta muốn ép kiểu về hay không bằng lệnh instanceof ở trên
    }
}