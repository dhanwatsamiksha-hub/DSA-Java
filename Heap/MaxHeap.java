
import java.util.Scanner;

public class MaxHeap {
    static int[] heap = new int[100];
    static int size = 0;

    static void insert(int value) {
        size++;
        int i = size;
        heap[i] = value;

        while (i > 1 && heap[i] > heap[i / 2]) {
            int temp = heap[i];
            heap[i] = heap[i / 2];
            heap[i / 2] = temp;
            i = i / 2;
        }
    }

    static void deleteMax() {
        if (size == 0) {
            System.out.println("Heap is empty");
            return;
        }

        System.out.println("Deleted: " + heap[1]);
        heap[1] = heap[size];
        size--;

        int i = 1;

        while (2 * i <= size) {
            int largest = 2 * i;

            if (largest + 1 <= size &&
                heap[largest + 1] > heap[largest]) {
                largest++;
            }

            if (heap[i] >= heap[largest]) {
                break;
            }

            int temp = heap[i];
            heap[i] = heap[largest];
            heap[largest] = temp;

            i = largest;
        }
    }

    static void display() {
        if (size == 0) {
            System.out.println("Heap is empty");
            return;
        }

        System.out.println("Max Heap:");
        for (int i = 1; i <= size; i++) {
            System.out.print(heap[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        insert(50);
        insert(30);
        insert(40);
        insert(10);
        insert(20);

        display();

        deleteMax();

        display();

        sc.close();
    }
}
