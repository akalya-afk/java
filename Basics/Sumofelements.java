package Basics;
import java.util.Arrays;
import java.util.Scanner;
public class Sumofelements {
	public static void main(String[] args) {
		Scanner ob=new Scanner(System.in);
		int num=ob.nextInt();
		int[] arr=new int[num];
		for(int i=0;i<arr.length;i++) {
			arr[i]=ob.nextInt();
		}
		//int sum=0;
		//int avg=0;
		
		for(int i=0;i<arr.length;i++) {
			
			if(arr[i]%2==0) {
			//sum=sum+arr[i];
	 //avg=sum/arr.length;
			
				System.out.println("i am even " + arr[i]);
			}
			//
			else {
				
				System.out.println("i am odd " + arr[i]);
			}
			
		}
		//System.out.println(sum);
		//System.out.println(avg);
		

}
	}
