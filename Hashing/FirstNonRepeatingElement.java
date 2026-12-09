
import java.util.HashMap;
import java.util.Scanner;

public class FirstNonRepeatingElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        HashMap<Integer, Integer> map = new HashMap<>();

        // Count frequency of each element
        for (int num : arr) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        // Find first non-repeating element
        boolean found = false;

        for (int num : arr) {
            if (map.get(num) == 1) {
                System.out.println("First non-repeating element: " + num);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("No non-repeating element found.");
        }

        sc.close();
    }
}
