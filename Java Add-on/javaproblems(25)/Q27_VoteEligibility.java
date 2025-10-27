package basic.to.intermediate;
import java.util.Scanner;
public class Q27_VoteEligibility {
	/**
	age>=18:
    Male:
        Room-5
    Female:
        Room-6
	Not Eligible
	 */

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  try (Scanner sc = new Scanner(System.in)) {
				System.out.println( "Enter Your Age");
				int age= sc.nextInt();
				if(age>=18) {
					System.out.println("You are eligible for voting");
				}
				else {
					System.out.println("you are not eligible for voting");
				}


		  }
	}
}


