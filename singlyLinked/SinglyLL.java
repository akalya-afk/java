package singlyLinked;
        import singlyLinked.Node;

        public class SinglyLL {
            Node head=null;
            
            void inBegin(int data) {
                Node newNode=new Node(data);
                newNode.next=head;
                head=newNode;
            }
            
            void display() {
                if(head==null) {
                    System.out.println("Empty linked list");
                    return;	
                    
                }
                Node current=head;
                while(current.next!=null) {
                    System.out.print(current.data+" --> ");
                    current=current.next;
                }
                System.out.println(current.data);
    }
            void end(int data) {
                Node newNode=new Node(data);
                if(head==null) {
                    head=newNode;
                    return;
                }
                Node current=head;
                while(current.next!=null) {
                    current=current.next;
                }
                current.next=newNode;
            }
void inPos(int data,int pos) {
    if(head==null || pos==0) {
        if(pos==0) {
            inBegin(data);
            return;
        }
        System.out.println("Index out of bound");
        return;
    }
    Node current=head;
    int cp=1;
    while(current!=null) {
        if(cp==pos) {
            Node newNode=new Node(data);
            newNode.next=current.next;
            current.next=newNode;
            return;
        }
        current=current.next;
        cp++;
    }
    System.out.println("Index out of bound");
}
        void delete(int val) {
            if(head==null) {
                System.out.println("LL is empty cant delete");
                return;
            }
            if(head.data==val) {
                head=head.next;
                return;
            }
            Node current=head;
            while(current.next!=null&&current.data!=val) {
                current=current.next;
            }
            if(current.next!=null) {
                current.next=current.next.next;
                return;
            }
            System.out.println(val+"is not in the list");        
        }
        void bubbleSort() {
            if(head==null) {
                return;
            }
            Node current=head;
            boolean flag=true;
            while(flag) {
                flag=false;
                while(current.next!=null) {
                    if(current.data>current.next.data) {
                        int temp=current.data;
                        current.data=current.next.data;
                        current.next.data=temp;
                        flag=true;
                    }
                    current=current.next;
                }
                current=head;
            }
        }
    }
   //6382189095936309256993442791709025031656