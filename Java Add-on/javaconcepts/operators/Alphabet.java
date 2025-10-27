package operators;
import java.util.Scanner;
public class Alphabet {

	public static void main(String[] args) {
		/*
		  Check if a character is an alphabet or not
   Write a program to check whether the given character is an alphabet.*
   Sample Input: A
   Sample Output: Alphabet


		 */
		
		Scanner in = new Scanner(System.in);
		System.out.println("Enter  char:");
		char ch = in.next().charAt(0);
		if((ch >= 'A' && ch <= 'Z') || (ch >= 'a' && ch <= 'z'))
		{
			System.out.println("Alphabet");
		}
		else
		{
			System.out.println("Is not Alphabet" );
		}
in.close();
	}

}
