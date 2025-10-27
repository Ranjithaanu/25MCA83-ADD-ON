package looping;
import java.util.Scanner;
public class PrintNumbers {

	public static void main(String[] args) {
		/* Print numbers from 1 to n
   Sample Input: 5
   Sample Output: 1 2 3 4 5
*/
		Scanner in =new Scanner(System.in);
		
		int n =5;
		//For Condition (intizational , condition , increment or Decrement)
		for (int i=1;i<=n; i++) {
			System.out.println(i);
			
		}
		in.close();

	}

	}


