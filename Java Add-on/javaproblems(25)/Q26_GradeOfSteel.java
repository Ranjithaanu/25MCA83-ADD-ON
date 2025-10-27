package basic.to.intermediate;

import java.util.Scanner;

public class Q26_GradeOfSteel {
	
	/**
A certain grade of steel is graded according to the following conditions:

1. "Hardness must" be greater than 50.
2. "Carbon content" must be less than 0.7
3. "Tensile strength" must be greater than 5600

The grades are as follows:
Grade is 10, if all three conditions are met.
Grade is 9, if conditions 1 and 2 are met.
Grade is 8, if conditions 2 and 3 are met.
Grade is 7, if conditions 1 and 3 are met.
Grade is 6, if only one condition is met.
Grade is 5, if none of the conditions are met.
	 */

	public static void main(String[] args) {
	Scanner sg = new Scanner(System.in);
		
		
		
		System.out.print("Enter the Hardness:");
		double Hardness = sg.nextDouble();
		
		System.out.print("Enter the Carbon:");
		double Carbon = sg.nextDouble();
		
		System.out.print("Enter the Tensile:");
		int tensile = sg.nextInt();
		
		boolean condition1 = Hardness > 50;
		boolean condition2 = Carbon < 0.7;
		boolean condition3 = tensile > 5600;
		
		int grade;
		 if (condition1 && condition2 && condition3)
	            grade = 10;
	        else if (condition1 && condition2)
	            grade = 9;
	        else if (condition2 && condition3)
	            grade = 8;
	        else if (condition1 && condition3)
	            grade = 7;
	        else if (condition1 || condition2 || condition3)
	            grade = 6;
	        else
	            grade = 5;

	        System.out.println("Grade of steel: " + grade);
	
sg.close();
	}

}
