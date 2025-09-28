import java.util.Stack;

public class EStack {
    public static void main(String[] args) {
        Stack<Integer> pila = new Stack<>();
        pila.push(10); pila.push(20);
        System.out.println("Elemento sacado: " + pila.pop());
    }
}
