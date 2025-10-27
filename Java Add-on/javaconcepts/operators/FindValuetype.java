package operators;
import java.util.Scanner;
public class FindValuetype {

	public static void main(String[] args) {
		/*
		 Check if a given integer is positive or negative
		   Write a program to check whether the given integer is positive, negative, or zero.*
		   Sample Input: -12
		   Sample Output: Negative
		   */
        
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the value:");
		int a = sc.nextInt();
		if(a>0) {
			System.out.println("positive");
		}
			else {
				System.out.println("Negative");
			}
		sc.close();
		}

	}


