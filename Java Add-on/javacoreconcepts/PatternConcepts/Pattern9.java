package PatternConcepts;

import java.util.Scanner;

public class Pattern9 {

		public static void main(String[] args) {
			// TODO Auto-generated method stub
	Scanner sc = new Scanner(System.in);
	//Right Angled Triangle
	System.out.println("Enter the number of rows:");
	int rows = sc.nextInt();
	int number = 1;

	for(int i = 1; i <= rows; i++)//i=rows; 
	{
		for(int j = 1; j <= i; j++) //right triangle
		
			{
			System.out.print(number+" ");
			number++;
		}
		
		System.out.println();
	}

	sc.close();
		}

	

}
