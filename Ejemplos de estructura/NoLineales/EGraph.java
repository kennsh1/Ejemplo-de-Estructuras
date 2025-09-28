package NoLineales;

import java.util.*;

public class EGraph {
    public static void main(String[] args) {
        Map<String, List<String>> grafo = new HashMap<>();
        grafo.put("A", Arrays.asList("B", "C"));
        grafo.put("B", Arrays.asList("A", "D"));
        System.out.println("Vecinos de A: " + grafo.get("A"));
    }
}

