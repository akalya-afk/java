package Basic;
import java.util.Scanner;
public class Pali {

	public static void main(String[] args) {
            String s1="amma";
            String s2=new StringBuilder(s1).reverse().toString();
            if(s1.equals(s2)) {
            	System.out.println("it is a palindrome");
            }
            else
            {
            	System.out.println("not a palindrome");
            }
	}

}
