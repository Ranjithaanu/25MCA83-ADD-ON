package conditionalStatement;
import java.util.Scanner;
public class PositionOfTriangle {

	public static void main(String[] args) {
		/*Check if 3 sides form a Triangle
   Check triangle condition: a + b > c, etc.
   Sample Input: 3 4 5
   Sample Output: Triangle is possible
*/
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter a number: ");
        int num = sc.nextInt();
		if(num % 2==0) {
			System.out.println("Even");
		} else {
			System.out.println("Odd");
		}
      sc.close();
	}

	}


