package conditionalStatement;

import java.util.Scanner;

public class FindVowels {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner in = new Scanner(System.in);
		System.out.println("Enter the char:(Ato Z):");
        char c = in.next().charAt(0);
        
//        if(c=='a'||c=='e'||c=='i'||c=='o'||c=='u')
        
        switch(c) {
        case 'a':
        	System.out.println(c+":is a vowel");
        	break;
        case 'e':
        	System.out.println(c+":is a vowel");
        	break;
        case 'i':
        	System.out.println(c+":is a vowel");
        	break;
        case 'o':
        	System.out.println(c+":is a vowel");
        	break;
        case 'u':
        	System.out.println(c+":is a vowel");
        	break;
        	default:
        		System.out.println(c+":is a constant");
        }
//        System.out.println(End.);
        in.close();
	}



	}


