package operators;
import java.util.Scanner;
public class SwapNumbers {

	public static void main(String[] args) {
		/*  Swap two numbers using a temporary variable
   Write a program to swap two integers using a temporary variable.*
   Sample Input: a = 5, b = 10
   Sample Output: a = 10, b = 5
*/
Scanner in = new Scanner(System.in);
System.out.println("Enter two numbers:");
int a = in.nextInt();
int b = in.nextInt();
int temp = a;
a=b;
b=temp;
System.out.println("Output:");
System.out.println( "a = " +a+ " , b = " +b);
in.close();
	}

}
