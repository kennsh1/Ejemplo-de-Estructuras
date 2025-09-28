package NoLineales;
import java.util.HashMap;
import java.util.Map;

public class EMap {
    public static void main(String[] args) {
        Map<String, Integer> mapa = new HashMap<>();
        mapa.put("a", 100); mapa.put("b", 200);
        System.out.println("Valor de 'a': " + mapa.get("a"));
    }
}
