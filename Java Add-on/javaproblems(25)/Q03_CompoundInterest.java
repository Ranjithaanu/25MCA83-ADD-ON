package basic.to.intermediate;

import java.util.Scanner;

public class Q03_CompoundInterest {
	
	/**
	 * This program calculates Compound Interest using the formula:
 		F = P × (1 + i)ⁿ
 		Where:
			P = Principal amount
			i = Rate/100
			n = Number of years
 			Here, F is the final amount (principal + interest)
	
		 Problem Flow:
		Input P, R, and N from user
		Calculate i = R / 100
		Use formula F = P × (1 + i)^N
		Display the final compound amount
		
		Input / Output Example:
		Input:
		Enter Principal Value: 10000  
		Enter Rate of Interest: 10  
		Enter No. of Years: 2
		Output:
		Compound Interest 12100.00
	 */
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

       
        System.out.print("Enter Principal Value: ");
        double P = sc.nextDouble();
        System.out.print("Enter Rate of Interest: ");
        double R = sc.nextDouble();
        System.out.print("Enter No. of Years: ");
        int N = sc.nextInt();

        // Div i = R / 100
        double i = R / 100;

        // Formula: F = P × (1 + i)^N
        double F = P * Math.pow((1 + i), N);

        System.out.printf("Compound Interest %.2f", F);

        sc.close();
    }


//Scanner → For user input
//Math.pow() → Used to calculate 
//System.out.printf() → Prints value with 2 decimal places
//Principal, Rate, or Final Amount can have decimal points (e.g., 10000.50 or 5.5%) USing Double
	

	//Scanner → For user input
	//Math.pow() → Used to calculate 
	//System.out.printf() → Prints value with 2 decimal places
	//Principal, Rate, or Final Amount can have decimal points (e.g., 10000.50 or 5.5%) USing Double

}
