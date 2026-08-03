import java.util.Scanner;

class HeapNode {
    private int[] heap;
    private int size;
    private int maxSize;

    public HeapNode(int maxSize) {
        this.maxSize = maxSize;
        this.size = 0;
        heap = new int[this.maxSize + 1];
        heap[0] = Integer.MAX_VALUE;
    }

    private int parent(int pos) { return pos / 2; }
    private int leftChild(int pos) { return 2 * pos; }

    private void swap(int fpos, int spos) {
        int tmp = heap[fpos];
        heap[fpos] = heap[spos];
        heap[spos] = tmp;
    }

    public void insert(int element) {
        if (size >= maxSize) {
            System.out.println("Heap is full!");
            return;
        }
        heap[++size] = element;
        int current = size;
        while (heap[current] > heap[parent(current)]) {
            swap(current, parent(current));
            current = parent(current);
        }
    }

    private void maxHeapify(int pos) {
        if (pos >= (size / 2) && pos <= size)
            return;
        int left = leftChild(pos);
        int right = (2 * pos) + 1;
        int largest = pos;
        if (left <= size && heap[left] > heap[largest])
            largest = left;
        if (right <= size && heap[right] > heap[largest])
            largest = right;
        if (largest != pos) {
            swap(pos, largest);
            maxHeapify(largest);
        }
    }

    public int extractMax() {
        if (size == 0) {
            System.out.println("Heap is empty!");
            return -1;
        }
        int popped = heap[1];
        heap[1] = heap[size--];
        maxHeapify(1);
        return popped;
    }

    public void display() {
        System.out.print("Heap elements: ");
        for (int i = 1; i <= size; i++) {
            System.out.print(heap[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HeapNode maxHeap = new HeapNode(10);
        
        System.out.println("*** HEAP OPERATIONS ***");
        System.out.println("1. Insert");
        System.out.println("2. Delete Max");
        System.out.println("3. Display");
        System.out.println("4. Exit");

        while (true) {
            System.out.println();
            System.out.print("Enter your choice: ");
            int ch = sc.nextInt();
            switch (ch) {
                case 1:
                    System.out.print("Enter element to insert: ");
                    int element = sc.nextInt();
                    maxHeap.insert(element);
                    break;
                case 2:
                    System.out.println("Deleted Max Element: " + maxHeap.extractMax());
                    break;
                case 3:
                    maxHeap.display();
                    break;
                case 4:
                    System.out.println("Exiting...");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
