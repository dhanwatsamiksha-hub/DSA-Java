
import java.util.PriorityQueue;
import java.util.Collections;

public class KthLargestElement {

    static int findKthLargest(int[] arr, int k) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        for (int num : arr) {
            minHeap.add(num);

            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }

        return minHeap.peek();
    }

    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50};
        int k = 2;

        if (k < 1 || k > arr.length) {
            System.out.println("Invalid value of K");
            return;
        }

        int result = findKthLargest(arr, k);

        System.out.println(k + "nd largest element: " + result);
    }
}
