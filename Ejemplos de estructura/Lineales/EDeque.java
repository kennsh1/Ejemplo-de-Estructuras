import java.util.ArrayDeque;
import java.util.Deque;

public class EDeque {
    public static void main(String[] args) {
        Deque<String> deque = new ArrayDeque<>();
        deque.addFirst("X");
        deque.addLast("Y");
        System.out.println("Deque: " + deque);
    }
}
