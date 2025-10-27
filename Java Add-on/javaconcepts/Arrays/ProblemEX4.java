package Arrays;

public class ProblemEX4 {

	public static void main(String[] args) {
		int[] arr = {10, 20, 30, 40, 50};//Direct Initializing the value
		
		int start = 0, end = arr.length-1;
		int temp;//Act as Temporary variable
		
		while(start < end) {
			temp = arr[start];//temp=arr[0]
			arr[start] = arr[end];//aa[0]=arr[4]
			arr[end]=temp;//arr[4]=ar[0]
			start++;//0(1)
			end--;//4(3)
		}
		System.out.println("Reversed arrays: ");
		for(int val:arr) {
			System.out.println(val+" ");
		}

	}

}
