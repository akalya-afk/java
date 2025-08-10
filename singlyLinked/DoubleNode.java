package singlyLinked;
public class DoubleNode {
	int data;
	DoubleNode next;
	DoubleNode prev;

}
class process extends DoubleNode{
	DoubleNode head;
	DoubleNode tail;
	void insertBegin(int data) {
	DoubleNode newnode=new DoubleNode();
			newnode.data=data;
			newnode.next=null;
			newnode.next=null;
	
		if(head == null) {
			head=newnode;
			tail=newnode;
		}
		else {
			//head.prev=newnode;
			//newnode.next=head;
			//head=newnode;
			tail.next=newnode;
			newnode.prev=tail;
			tail=newnode;
		}}
		

	void display() {
		DoubleNode temp=new DoubleNode();
		temp=head;
		while(temp!=null) {
			System.out.println(temp.data);
			temp=temp.next;
		}
	}
public class singlyLinked extends process{
	public static void main(String args[]) {
		
	}
}
}