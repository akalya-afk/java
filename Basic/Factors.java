package Basic;

public class Factors {
		    public static void main(String[] args) {
		    int num=15;
		    int count=2;
		    System.out.println(1);
		        for(int i=2;i<=num/2;i++ ) {
		            if(num%i==0){
		                System.out.println(i);
		                count++;
		            }
		        }
		                System.out.println(num);
		                System.out.println("fact count:"+count);
		                if(count==2){
		                    System.out.println(num+ "is a prime number");
		                }
		                else {
		                    System.out.println(num+ "is not a prime number");
		                }
		    }
		
	}


