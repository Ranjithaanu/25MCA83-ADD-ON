package conditionalStatement;

import java.util.Scanner;

public class IdentifyTheType {

	public static void main(String[] args) {
		/* Alphabet, Number, or Special Character
   Identify the type of the character.
   Sample Input: @
   Sample Output: Special Character
*/
			Scanner sc = new Scanner(System.in);
	        System.out.print("Enter a character: ");
	        char ch = sc.next().charAt(0);
			if(Character.isLetter(ch)) {
				System.out.println("Alphabet");
			} else if(Character.isDigit(ch)) {
				System.out.println("Number");
			} else {
				System.out.println("Special character");
			
			}
			sc.close();

		}

	
	}


