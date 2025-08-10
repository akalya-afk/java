package Queue;
    import java.util.PriorityQueue;

    public class Priority{
        public static void main(String[] args) {
            PriorityQueue<Integer> pr = new PriorityQueue<>();
            pr.add(5);
            pr.add(1);
            pr.add(8);
            System.out.println( pr.poll()); 
        }
    }
