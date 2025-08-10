package Basic;
import java.util.Arrays;
public class Count {
	public static void main(String[] args) {
		int count=0;
		int arr[]= {23,34,12,15,21};
		//int count=0;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]%3==0) {
				count=count+1;
				
			}
			//System.out.println(count);
			
			
		}
		System.out.println(count);
	
		}

}
