
import java.util.HashMap;
import java.util.Map;

public class HashMapExample {
    public static void main(String[] args) {

        HashMap<Integer, String> map = new HashMap<>();

        // Insert elements
        map.put(1, "Java");
        map.put(2, "Python");
        map.put(3, "C++");

        // Display HashMap
        System.out.println("HashMap: " + map);

        // Access value
        System.out.println("Value at key 2: " + map.get(2));

        // Search key
        System.out.println("Contains key 1: "
                + map.containsKey(1));

        // Remove element
        map.remove(3);

        // Traverse HashMap
        System.out.println("After removing key 3:");

        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " = "
                    + entry.getValue());
        }
    }
}
