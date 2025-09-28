package NoLineales;

import java.util.PriorityQueue;

public class EPriorityQueue {
    public static void main(String[] args) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        pq.add(3); pq.add(1); pq.add(2);
        System.out.println("Elemento con mayor prioridad: " + pq.poll());
    }
}

