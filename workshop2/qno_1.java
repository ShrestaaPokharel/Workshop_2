package workshop2;
import java.util.Scanner;
public class qno_1 {
	public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       System.out.println("enter the length: ");
       double length = sc.nextDouble();
       
       System.out.println("enter the breadth");
       double breadth = sc.nextDouble();
       
       if (length == breadth) {
    	   System.out.println ("number is square");
       }
       else {
    	   System.out.println("number is not square");
    	   sc.close();
       }
	}
}
