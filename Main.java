import java.util.Scanner;

public class Main {

    public static String calculateExemption(int familyIncome, float gpa) {

        // Kiểm tra dữ liệu đầu vào
        if (familyIncome < 0 || familyIncome > 50) {
            return "INVALID INPUT";
        }

        if (gpa < 0 || gpa > 4.0) {
            return "INVALID INPUT";
        }

        // Xét miễn học phí
        if (familyIncome <= 5 && gpa >= 3.6) {
            return "100%";
        }

        if (familyIncome <= 10 && gpa >= 3.0) {
            return "50%";
        }

        if (familyIncome <= 15 && gpa >= 2.5) {
            return "25%";
        }

        return "Không được miễn";
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhập thu nhập gia dinh (triệu vnđ / tháng): ");
        int familyIncome = scanner.nextInt();

        System.out.print("Nhập GPA: ");
        float gpa = scanner.nextFloat();

        String result = calculateExemption(familyIncome, gpa);

        System.out.println("Kết quả: " + result);

        scanner.close();
    }
}