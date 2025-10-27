package addon_test;
import java.util.Scanner;
public class CountEvenAndOddNumbers {

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		System.out.println("Count Even and Odd Numbers:");
		int n = in.nextInt();
		
		 int EvenCount = 0, OddCount = 0;

	        for (int i = 1; i <= n; i++) {
	            if (i % 2 == 0)
	                EvenCount++;
	            else
	                OddCount++;
	        }

	        System.out.println("Even Count = " + EvenCount);
	        System.out.println("Odd Count = " + OddCount);

	        in.close();


	}

}
