package Queue;

public class QueueDriver {
    public static void main(String[] args) {
        QueueLL q = new QueueLL();

        // Adding elements to the queue
        q.add(0);
        q.add(1);
        q.add(2);
        q.add(3);

        // Polling and printing values
        int val = q.poll();
        System.out.println((val == Integer.MIN_VALUE) ? "Underflow" : val);

        val = q.poll();
        System.out.println((val == Integer.MIN_VALUE) ? "Underflow" : val);

        val = q.poll();
        System.out.println((val == Integer.MIN_VALUE) ? "Underflow" : val);

        val = q.poll();
        System.out.println((val == Integer.MIN_VALUE) ? "Underflow" : val);

        val = q.poll();
        System.out.println((val == Integer.MIN_VALUE) ? "Underflow" : val);

        val = q.poll();
        System.out.println((val == Integer.MIN_VALUE) ? "Underflow" : val);
    }
}
