package Basics;

public class Revword {
	public static void main(String[] args) {
		String[] fav=new String[5];
		String[] favour= {"chicken briyani","chic nood","chic fry","french fry","pallipalayam chic"};
		for(int i=0;i<fav.length;i++) {
			fav[i]=favour[i];
		}
		System.out.println("Elakkiya's favourites: ");
		for(String fa:fav) {
			System.out.println(fa);
			
		}
	}

}
