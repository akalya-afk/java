package Queue;

public class DequeDriver {
public static void main(String[] args) {
	DoubleEnded cq=new DoubleEnded();
	cq.add("akshaya");
	cq.add("abi");
	cq.addFirst("vidhya");
	cq.addFirst("jeni");
	cq.add("hari");
	cq.add("ani");
	String data=cq.poll();
	System.out.println((data==null)?"underflow":data);
	data=cq.pollLast();
	System.out.println((data==null)?"underflow":data);
	data=cq.pollLast();
	System.out.println((data==null)?"underflow":data);
	String dat=cq.poll();
	System.out.println((data==null)?"underflow":data);
	
}
}
