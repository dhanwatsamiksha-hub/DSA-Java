
public class MinHeap {
    static int[] heap = new int[100];
    static int size = 0;

    static void insert(int value) {
        size++;
        int i = size;
        heap[i] = value;

        while (i > 1 && heap[i] < heap[i / 2]) {
            int temp = heap[i];
            heap[i] = heap[i / 2];
            heap[i / 2] = temp;
            i = i / 2;
        }
    }

    static void deleteMin() {
        if (size == 0) {
            System.out.println("Heap is empty");
            return;
        }

        System.out.println("Deleted: " + heap[1]);

        heap[1] = heap[size];
        size--;

        int i = 1;

        while (2 * i <= size) {
            int smallest = 2 * i;

            if (smallest + 1 <= size &&
                heap[smallest + 1] < heap[smallest]) {
                smallest++;
            }

            if (heap[i] <= heap[smallest]) {
                break;
            }

            int temp = heap[i];
            heap[i] = heap[smallest];
            heap[smallest] = temp;

            i = smallest;
        }
    }

    static void display() {
        System.out.println("Min Heap:");
        for (int i = 1; i <= size; i++) {
            System.out.print(heap[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        insert(50);
        insert(30);
        insert(40);
        insert(10);
        insert(20);

        display();

        deleteMin();

        display();
    }
}
