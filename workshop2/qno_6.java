package workshop2;
import java.util.Scanner;
public class qno_6 {
	public static void main(String[] args) {
			
	Scanner sc = new Scanner(System.in);
	
	System.out.println("Enter a number: ");
	double num = sc.nextDouble();
	
	if (num % 2 == 0) {
		System.out.println("the number is even");
	}
	else {
		System.out.println("the number is odd");
	}
			   
	}
}
