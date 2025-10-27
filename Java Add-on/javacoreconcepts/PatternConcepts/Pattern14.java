package PatternConcepts;

import java.util.Scanner;

public class Pattern14
{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number of the rows:");
		
		int rows = sc.nextInt();
		//int number = 1;
		
		for(int i=1;i<=rows;i++) {
		
			for(int j=1;j<=rows;j++) {
				if(j==i || j==rows-i+1){
				System.out.print(i);
				}
				else {
					System.out.print(" ");
				}
			
			}
			System.out.println();
		}
		sc.close();

	}

}
