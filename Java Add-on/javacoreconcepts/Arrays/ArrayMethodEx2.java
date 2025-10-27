package Arrays;

import java.util.Arrays;
public class ArrayMethodEx2 {

	public static void main(String[] args) {
		//sort an array
		int[] arr = {5, 8, 6, 4, 7};
		
		System.out.println("Before sorting: "+Arrays.toString(arr));
		Arrays.sort(arr);
		System.out.println("\n After Sorting: "+Arrays.toString(arr));
		//Copy an array
		
				int[] original = {4, 8, 6, 3, 0};
				
				System.out.println("\n original elements: "+Arrays.toString(original));
				int[] copy = Arrays.copyOf(original, original.length);
				
				System.out.println("\n Copying entire elements: "+Arrays.toString(copy));
				
				int[] copyRange = Arrays.copyOfRange(original, 0, 3);//des-1
				
				System.out.println("\n Copy based on Range: "+Arrays.toString(copyRange));

	}

}
