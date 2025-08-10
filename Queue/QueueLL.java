package Queue;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class QueueLL {
    private Node front, rear;

    public QueueLL() {
        this.front = this.rear = null;
    }

    // Add element to the queue
    public void add(int data) {
        Node newNode = new Node(data);
        if (rear == null) {
            front = rear = newNode;
            return;
        }
        rear.next = newNode;
        rear = newNode;
    }

    // Remove and return the front element
    public int poll() {
        if (front == null) {
            return Integer.MIN_VALUE; // Queue is empty (Underflow)
        }
        int value = front.data;
        front = front.next;
        if (front == null) {
            rear = null;
        }
        return value;
    }
}
