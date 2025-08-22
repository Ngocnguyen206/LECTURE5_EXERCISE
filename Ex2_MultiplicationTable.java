package Lec5_if;
import java.util.Scanner;
public class Ex2_MultiplicationTable {
     public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập một số từ 2 đến 9 để in bảng cửu chương: ");
        int number = scanner.nextInt();
        System.out.println("Bảng cửu chương " + number + ":");
        for (int i = 1; i <= 10; i++) {
            System.out.println(number + " x " + i + " = " + (number * i));
        }
        scanner.close();
    }
}
