package PatternConcepts;
import java.util.Scanner;
public class Pattern1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner sc = new Scanner(System.in);
//Right Angled Triangle
System.out.println("Enter the number of rows:");
int rows = sc.nextInt();

//for(int i = 1; i <= rows; i++)//i=rows; i>=1;1--
	for(int i = rows; i >= 1; i--)//inverted left triangle
{
	//for(int j = 1; j <= i; j++) //right triangle
	//for(int j=1;j<=rows;j++)//sqare
		for(int j = rows; j < i; j--) //inverted left triangle
	//for(int j = 1; j <= rows-i; j++)//triangle
		{
		System.out.print(" ");
	}
	
	for(int k=1;k<=i;k++) {
		System.out.print(" *");}//triangle
	System.out.println();
}

sc.close();
	}

}
