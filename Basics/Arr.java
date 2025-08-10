package Basics;
import java.util.Arrays;
public class Arr {
	public static void main(String args[]) {
		//int[] numbers= {1,2,3,4,5};
		//numbers[2]=17;
	//System.out.println("updated array");	
		String[] colors= {"blue","black","red","white"};
		for(String col:colors) {
			System.out.println(col);
		}
		colors[2]="yellow";
		System.out.println("updated array");
		for(int i=0;i<colors.length;i++) {
			System.out.println(colors[i]);
			
		}
		//System.out.println("your element :  " + numbers[0]);
		//System.out.println(names[i]);
		
	}

}
