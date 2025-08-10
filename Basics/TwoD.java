package Basics;
import java.util.Arrays;
public class TwoD {
public static void main(Stringss args[]) {
	int arr[][]= {{1,2,3,4},
			{5,6,7,8},
			{9,10,11,12}
	};
	System.out.println(arr.length);
	System.out.println(arr[1].length);
	for(int row=0;row<arr.length;row++) {
		for(int col=0;col<arr[row].length;col++) {
			System.out.print(arr[row][col]+" ");
		}
		System.out.println();
	}
	
	}

	
}

