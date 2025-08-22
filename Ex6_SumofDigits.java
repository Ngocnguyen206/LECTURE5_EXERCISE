package Lec5_if;
import java.util.Scanner;
public class Ex6_SumofDigits {
     public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập một số nguyên dương: ");
        int number = scanner.nextInt();
        int originalNumber = number;
        int sum = 0;
        while (number > 0) {
            int digit = number % 10;
            sum += digit;
            number /= 10;
        }
        System.out.println("Tổng các chữ số của " + originalNumber + " là: " + sum);
        scanner.close();
    }
    
}
