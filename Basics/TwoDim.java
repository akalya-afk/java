package Basics;
import java.util.Scanner;
import java.util.Arrays;
public class TwoDim {
    public static void main(Stringss[] args) {
    	 Scanner sc = new Scanner(System.in);
         int arr[][]=new int[3][4];
         for(int row=0;row<arr.length;row++) {
             for(int col=0;col<arr.length;col++) {
                 arr[row][col]=sc.nextInt();
             }
         }
         for(int row=0;row<arr.length;row++) {
             for(int col=0;col<arr.length;col++) {
                 System.out.print(arr[row][col]+" ");
             }
             System.out.println();
         }
}
}