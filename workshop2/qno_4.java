package workshop2;
import java.util.Scanner; 
public class qno_4 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the age of the 1st person");
		double age1 = sc.nextDouble();
		
		System.out.println("Enter the age of 2nd person");
		double age2 = sc.nextDouble();
		
		if ( age1 >= age2) {
			System.out.println("age1 is the oldest");
			} 
		else {
			System.out.println("age1 is the yongest");
		}
		if (age2 >= age1){
			System.out.println("age2 is the oldest");
		}
		else {
			System.out.println("age2 is the yongest");
		}
		
	}
}
