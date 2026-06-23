import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Nhập cân nặng: ");
        float weight = Float.parseFloat(input.nextLine());

        System.out.print("Nhập chiều cao: ");
        float height = Float.parseFloat(input.nextLine());

        System.out.printf("Chỉ số BMI la: %.2f", weight / (height * height));
    }
}
