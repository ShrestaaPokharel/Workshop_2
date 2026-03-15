package workshop2;
import java.util.Scanner;
public class qno_2 {
	public static void main(String[]args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter a number: ");
		double number = sc.nextDouble();
		for (double i = 1;i <=10; i++) {
			System.out.println(number + " x " + i + " = " + (number * i));
			sc.close();
		}
	}
}
