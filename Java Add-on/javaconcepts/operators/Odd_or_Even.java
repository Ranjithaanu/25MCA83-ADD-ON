package operators;
import java.util.Scanner;
public class Odd_or_Even {

	public static void main(String[] args) {
		/*Check whether a number is odd or even
		   Write a program to check if the given integer is odd or even.*
		   Sample Input: 7
		   Sample Output: Odd 
		   */
		Scanner sc = new Scanner(System.in);
	    System.out.println("Enter a number: ");
	    
		int num=sc.nextInt();
	    
	    if(num % 2==0) {
	    System.out.println(" even");
		} else {
	    	System.out.println(" odd");
	    }
	    sc.close();


	}

}
