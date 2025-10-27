package conditionalStatement;

import java.util.Scanner;

public class SwitchCase_Calculator {

	public static void main(String[] args) {
		/* Switch Case Calculator
   Build a calculator using switch case.
   Sample Input: 5 + 2
   Sample Output: 7
*/		 
		Scanner input = new Scanner(System.in);
char operator;
Double number1, number2, result;


     System.out.println("Choose an operator: +, -, *, or /");
    operator = input.next().charAt(0);

     System.out.println("Enter first number");
    number1 = input.nextDouble();

    System.out.println("Enter second number");
    number2 = input.nextDouble();

    switch (operator) {
    case '+':
        result = number1 + number2;
        System.out.println(number1 + " + " + number2 + " = " + result);
        break;

      // performs subtraction between numbers
      
      default:
        System.out.println("Invalid operator!");
        break;
       
    }
    
    input.close();


		  

    
	}
}
    

	


