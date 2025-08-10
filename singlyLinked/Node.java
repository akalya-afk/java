package singlyLinked;

public class Node {
	int data;
    Node next;
    Node(int data){
        this.data=data;
        next=null;
    }
public static void main(String[] args) {
Node newNode=new Node(5);
System.out.println(newNode.data);
System.out.println(newNode.next);
System.out.println(newNode);

}
}
