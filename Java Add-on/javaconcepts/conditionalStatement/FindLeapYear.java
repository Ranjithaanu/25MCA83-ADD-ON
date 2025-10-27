package conditionalStatement;
import java.util.Scanner;
public class FindLeapYear {

	public static void main(String[] args) {
		/* Check Leap Year or Not
   Check if a given year is a leap year.
   Sample Input: 2024
   Sample Output: Leap Year
*/
		Scanner sc = new Scanner(System.in);
        System.out.print("Enter a year: ");
        int year = sc.nextInt();
	
		if((year % 4 ==0 && year % 100 !=0) || (year % 400 == 0)) {
			System.out.println("Leap year");
			
		} else {
			System.out.println("Not a Leap year");
		}
		sc.close();

	}

	}


