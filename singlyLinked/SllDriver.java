package singlyLinked;

public class SllDriver {
public static void main(String[] args) {
	SinglyLL sll=new SinglyLL();
	sll.display();
	sll.inBegin(25);
	sll.inBegin(5);
	sll.display();
	 sll.end(70);
	 sll.display();
	 sll.inPos(35,2);
	 sll.display();
	 sll.delete(50);
	 sll.display();
	 sll.bubbleSort();
     sll.display();


}
}
