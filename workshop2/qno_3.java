package workshop2;
import java.util.Scanner;

public class qno_3 {
 public static void main(String[]args) {
	 Scanner sc= new Scanner(System.in);
	 System.out.println("Enter the mark of the student: ");
	 double number = sc.nextDouble();
	 
	 if (number > 90) {
		 System.out.println("you got A+");}
	 
	 else if (number >= 80 && number <= 90) {
         System.out.println("You got A");
     }

     else if (number >= 70 && number < 80) {
         System.out.println("You got B+");
     }

     else if (number >= 60 && number < 70) {
         System.out.println("You got B");
     }

     else if (number >= 50 && number < 60) {
         System.out.println("You got C+");
     }

     else if (number >= 40 && number < 50) {
         System.out.println("You got C");
     }

     else {
         System.out.println("You failed the test");
     }

 }
} 
