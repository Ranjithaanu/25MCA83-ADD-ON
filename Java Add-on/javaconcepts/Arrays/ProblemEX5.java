package Arrays;

public class ProblemEX5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = {15, 2, 7, 20, 9};
		
		int max = arr[0];//15
		
		for(int i=1;i<arr.length;i++) {
			if(arr[i]>max) {
				max = arr[i];
			}
		}
		System.out.println("Largest element: "+max);

	}

}
