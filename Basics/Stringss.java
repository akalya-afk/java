package Basics;
import java.util.Scanner;
public class Stringss {
	public static void main(String args[]) {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter your string:");
	String str=sc.nextLine();
	//String st1="north";
	String res="";

	for(int i=0;i<str.length();i++) {
		char ch=str.charAt(i);
		res=ch+res;
	}
System.out.println(res);


}
}
