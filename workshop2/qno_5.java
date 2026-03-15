package workshop2;
import java.util.Scanner;

public class qno_5 {
	
	public static void main(String[] args) {
		
	   Scanner sc = new Scanner(System.in);
	   
	   System.out.println(" Do you have any medical condition ?");
	   String ans = sc.next();
	   
	   if (ans.equals("yes")){
		   System.out.println("you are not allowed to sit in exam");
	   }
	   else {
		   System.out.println("you are allowed to sit in exam");
	   }
	}
}
		
