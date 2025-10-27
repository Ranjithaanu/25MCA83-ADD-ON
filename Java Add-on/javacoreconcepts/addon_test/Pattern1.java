package addon_test;

import java.util.Scanner;

public class Pattern1 {

	public static void main(String[] args) {
		Scanner pt1 = new Scanner(System.in);
		System.out.println("Enter the number of rows:");
		int rows = pt1 .nextInt();
		int number = 1;

		for(int i = 1; i <= rows; i++)
		{
			for(int j = 1; j <= i; j++) 
			
				{
				System.out.print(number+" ");
				number++;
			}
			
			System.out.println();
		}

		pt1.close();
			}


	}


