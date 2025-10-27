package operators;
import java.util.Scanner;
public class Swap_values {

	public static void main(String[] args) {
		/*
		 * Swap two numbers without using a temporary variable
   Write a program to swap two integers without using a temporary variable.*
   Sample Input: a = 5, b = 10
   Sample Output: a = 10, b = 5

		 */
Scanner in = new Scanner(System.in);
System.out.println("Enter two valus:");
		int a = in.nextInt();
		int b = in.nextInt();
		a=a+b;//15
		b=a-b;//5
		a=b+b;//10
		
		System.out.println("a = "+a+" ,b = "+b);
		in.close();
	}

}
