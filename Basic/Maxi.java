package Basic;
import java.util.Scanner;
public class Maxi {
	public static void main(String args[]) {
		Scanner sc=new Scanner(System.in);
		int num=sc.nextInt(); 
		int[] arr=new int[num];
		for(int i=0;i<num;i++) {
			arr[i]=sc.nextInt();
		}
		int max=arr[0];
		int maxindex=0;
		for(int i=0;i<arr.length;i++) {
			if(max<arr[i]) {
				max=arr[i];
				maxindex=i;
				//System.out.println(max);
				}
			//int secmax=arr[0];
		//for(i=0;i<arr.length;i++) {
			//if(arr[i]!=max && arr[i]<max) {
				//secmax=arr[i];
				//System.out.println(secmax);
			}
		System.out.println(max);
		System.out.println(maxindex);
			
		}
			
		//}
		
		
		

}
