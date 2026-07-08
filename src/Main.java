public class Main {
    public static void main(String[] args) {
        // Khởi tạo đối tượng sinh viên cụ thể
        Student student1 = new Student();
        student1.studentId = "SV001";
        student1.studentName = "Nguyễn Văn A";
        student1.age = 20;

        // Hiển thị thông tin cơ bản
        student1.displayData();

        // Gọi phương thức tính điểm trung bình và lưu kết quả vào biến avgScore
        // Ví dụ truyền điểm: Toán = 8.5, Lý = 7.0, Hóa = 9.0
        double avgScore = student1.calculateAvgScore(8.9, 7.0, 9.0);

        // In kết quả điểm trung bình ra màn hình
        System.out.printf("Điểm trung bình học kỳ: %.2f\n", avgScore);
        // Lưu ý: %.2f giúp làm tròn kết quả đến 2 chữ số thập phân cho đẹp mắt
    }
}