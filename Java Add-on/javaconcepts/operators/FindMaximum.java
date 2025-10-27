package operators;
import java.util.Scanner;
public class FindMaximum {

	public static void main(String[] args) {
		/*  Find maximum of 2, 3, and 4 numbers using ternary operator
   Write a program to determine the maximum among 2, 3, and 4     integers using ternary operator.*
   Sample Input: 5 8 3 10
   Sample Output: Maximum: 10
   Ternary operator syntax:
   condition? value_if_true: value_if_false
*/
Scanner sc = new Scanner(System.in);
System.out.print("Enter four integers:");
int a = sc.nextInt();
int b = sc.nextInt();
int c = sc.nextInt();
int d = sc.nextInt();
int max = (a > b)? a : b;
max = (max > c)? max : c;
max = (max > d)? max : d;

System.out.println("Maximum:"+max);

sc.close();

	}

}
