package Lec5_if;
import java.util.Scanner;
public class Ex5_CalculateFactorial {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập một số nguyên không âm N: ");
        int n = scanner.nextInt();
        long factorial = 1;
        if (n >= 0) {
            for (int i = 1; i <= n; i++) {
                factorial *= i;
            }
            System.out.println("Giai thừa của " + n + " là: " + factorial);
        } else {
            System.out.println("Không thể tính giai thừa cho số âm.");
        }
        scanner.close();
    }
    
}
