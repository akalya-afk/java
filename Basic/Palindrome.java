package Basic;

import java.util.Scanner;
public class Palindrome {
        public static void main(String[] args) {
            Scanner sc=new Scanner(System.in);
            int n=sc.nextInt();
            int a=n;
            int rev=0;
            while(n>0) {
                int digit=n%10;
                rev=(rev*10)+digit;
                n=n/10;
            }
            if(rev==a) {
                System.out.println("Palindrome");
            }else {
                System.out.println("Not a palindrome");
            }
            sc.close();
        }

    }
