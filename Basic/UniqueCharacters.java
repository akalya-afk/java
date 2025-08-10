package Basic;
import java.util.HashSet;
public class UniqueCharacters {
	    public static void main(String[] args) {
	        String str = "programmingiiiii";
	        HashSet<Character> set = new HashSet<>();

	        System.out.println("Unique characters:");
	        for (int i = 0; i < str.length(); i++) {
	            char ch = str.charAt(i);
	            if (set.add(ch)) {
	                System.out.println(ch);
	            }
	        }
	    }
	}
