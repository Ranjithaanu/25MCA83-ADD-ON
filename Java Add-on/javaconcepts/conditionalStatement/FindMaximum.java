package conditionalStatement;
import java.util.Scanner;
public class FindMaximum {

	public static void main(String[] args) {
		/*Find maximum of 2, 3, 4 numbers
   Use if-else ladder or nested if to find the maximum.
   Sample Input: 7 15 3 9
   Sample Output: Maximum: 15*/
		Scanner sc = new Scanner(System.in);
        System.out.print("Enter four numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int d = sc.nextInt();
        
    int max=a;
	if(b>max) {
		max=b;
		
	}
	if(c>max) {
		max=d;
	}
	System.out.println("Maximum: "+ max);


    sc.close();

}

	}


