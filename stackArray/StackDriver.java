package stackArray;
public class StackDriver {
public static void main(String[] args) {
	StackArray st=new StackArray();
	System.out.println(st.capacity);
	st.push("Aravind");
	st.push("Aditya");
	st.push("suren");
	st.push("darshan");
	st.push("Ashwin");
	st.push("Abdul");
	System.out.println((st.peek()==null)?"underflow":st.peek());
    String res=st.pop();
    System.out.println((res==null)?"underflow":res); 
    res=st.pop();
    System.out.println((res==null)?"underflow":res);
}
}
