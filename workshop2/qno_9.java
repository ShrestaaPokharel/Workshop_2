package workshop2;
import java.util.Scanner;
public class qno_9 {
	 public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter the value of n: ");
	        int n = sc.nextInt();

	        int count = 1;
	        int sum = 0;

	        while (count <= n) {
	            sum = sum + (2 * count);
	            count++;
	        }

	        System.out.println("Sum of first " + n + " even numbers = " + sum);

	        sc.close();
	    }
	}
