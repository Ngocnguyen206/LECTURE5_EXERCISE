package Lec5_if;
import java.util.Scanner;
public class Ex1_CalculatetheSumofNumbersfrom1toN {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập một số nguyên dương N: ");
        int n = scanner.nextInt();
        long sum = 0;
        for (int i = 1; i <= n; i++) {
            sum += i;
        }
        System.out.println("Tổng các số từ 1 đến " + n + " là: " + sum);
        scanner.close();
    }
}