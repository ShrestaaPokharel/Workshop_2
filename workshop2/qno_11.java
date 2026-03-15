package workshop2;
import java.util.Scanner;
public class qno_11 {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        double num = sc.nextDouble();
        double factorial = 1;
        for (double i = 1; i <= num; i++) {
            factorial = factorial * i;
        }
        System.out.println("Factorial of " + num + " = " + factorial);
        sc.close();
    }
}
