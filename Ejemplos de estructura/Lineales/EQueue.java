import java.util.LinkedList;
import java.util.Queue;

public class EQueue {
    public static void main(String[] args) {
        Queue<String> cola = new LinkedList<>();
        cola.add("uno"); cola.add("dos");
        System.out.println("Primer elemento: " + cola.poll());
    }
}
