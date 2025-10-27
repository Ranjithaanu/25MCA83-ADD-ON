package basic.to.intermediate;

import java.util.Scanner;

public class Q02_SimpleInterest {
	
	/**
	 * Write a Java program to calculate Simple Interest using the formula:
 		SI = (P × N × R) / 100
 		Where:
		P = Principal amount
		N = Number of years
		R = Rate of interest
		
		Problem Flow:
		User inputs:
			Principal (P)
			Rate (R)
			Years (N)
		Program calculates:
			SI = (P × N × R) / 100
		Output displays the Simple Interest value.
		
		Input / Output Example:
		Input:
		Enter Principal Amount: 10000  
		Enter Rate of Interest: 5  
		Enter No. of Years: 2
		Output:
		Simple Interest = 1000.00
	 */
public static void main(String[] args) {
		
		// Object creation 
		Scanner in = new Scanner(System.in);
		
		
		
		//get the input
		System.out.println("Enter the principal Amount:");
		 double p = in.nextDouble();

		System.out.println("Enter Rate of Interest:");
		 double n = in.nextDouble();

		System.out.println("Enter No. of years:");
		 double r = in.nextDouble();

		
		// Process the Result
		double si =  (p * n * r) / 100;
		
		//print the output
		 System.out.printf("Simple Interest = %.2f", si);// Printf is Using the Calcuate the Function
in.close();
	
				
}
}
