package Basics;
import java.util.Arrays;
import java.util.Scanner;
public class Rotation {
	public static void main(Stringss args[]) {
		int arr[]= {1,2,3,4,5};
		int n=2;
		for(int j=1;j<n;j++) {
			int temp=arr[arr.length-1];
			for(int i=arr.length-1;i>0;i--) {
				arr[i]=arr[i-1];
			}
			arr[0]=temp;
		}
		System.out.println(Arrays.toString(arr));
	}

}
