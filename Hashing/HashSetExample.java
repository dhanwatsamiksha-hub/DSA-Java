
import java.util.HashSet;

public class HashSetExample {
    public static void main(String[] args) {

        HashSet<Integer> set = new HashSet<>();

        // Add elements
        set.add(10);
        set.add(20);
        set.add(30);
        set.add(10);

        System.out.println("HashSet: " + set);

        // Search element
        System.out.println("Contains 20: " + set.contains(20));

        // Remove element
        set.remove(30);

        System.out.println("After removing 30: " + set);

        // Display elements
        System.out.println("Elements:");

        for (int num : set) {
            System.out.println(num);
        }

        System.out.println("Total elements: " + set.size());
    }
}
