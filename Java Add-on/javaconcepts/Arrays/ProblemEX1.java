package Arrays;

public class ProblemEX1 {

	public static void main(String[] args) {
		int[] arr = {1, 2, 3, 4, 5};//Initializing the value to array
		
		int sum = 0;//Local variable initialization
		
		//Iterating using for each loop 
		for(int num:arr) {
			sum+=num;//sum = sum+num
		}
		System.out.println("The sum of array: "+sum);

	}

}
