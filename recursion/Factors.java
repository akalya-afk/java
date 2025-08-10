package recursion;

public class Factors {
	void findfactor(int num,int i) {
		if(i>num) {
			return;
		}
		if(num%i==0) {
			System.out.println(i);

		}
		findfactor(num,i+1);
		
	}
	public static void main(String[] args) {
		Factors p=new Factors();
		p.findfactor(15, 1);
	}
}
		                                                    //for(int i=1;i<=num;i++) {
			                                                //if(num%i==-0) {				 			                                           //System.out.println(i);
			                                               	                                                    //}
	

