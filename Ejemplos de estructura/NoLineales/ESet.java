package NoLineales;
import java.util.HashSet;
import java.util.Set;

public class ESet {
    public static void main(String[] args) {
        Set<Integer> conjunto = new HashSet<>();
        conjunto.add(1); conjunto.add(2); conjunto.add(2);
        System.out.println("Set: " + conjunto);
    }
}