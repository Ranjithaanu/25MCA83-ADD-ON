package CoreConcepts;

import java.util.Scanner;

public class Looping {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner in = new Scanner(System.in);
	      //25MCA64
//	      //initialization,condition-checking,increment/increment
//	      for(int i=64;i<=124;i++) {
//	      System.out.println("25MCA"+i);
//	      System.out.println("Enter Name: ");
//	      String name = in.nextLine();
//	      System.out.println("Your Name:"+name);
//	      System.out.println("----------------------------------------------------------");
//	      }
	      String name = "abc";
	      for(int i=0;i<=name.length();i++)
	      {
	    	  System.out.println(name.charAt(i));
	    	  //System.out.println("%c", name.);
	      }
	      //close the object
	      in.close();
		}
	}


