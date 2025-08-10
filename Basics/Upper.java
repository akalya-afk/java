package Basics;
import java.util.Scanner;
public class Upper {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String str=sc.nextLine();
		String res="";
		for(int i=0;i<str.length();i++) {
			char ch=str.charAt(i);
		
		if(ch>=65 && ch<=97) {
		 ch=(char)(ch+32);
		}
		else if(ch>=97 && ch<=122) {
			ch=(char)(ch-32);
		}
		 res=ch+res;
		}
		
		System.out.println(res);
		
	}

}
