import java.util.NoSuchElementException;
import java.util.Scanner;

public class CircullarArray<E> {

    private static final int DEFAULT_CAPACITY = 5;

    // Renamed identifiers
    private int start;
    private int end;
    private int total;
    private E[] data;

    // Constructors
    public CircullarArray(int capacity) {
        start = 0;
        end = 0;
        total = 0;
        data = (E[]) new Object[capacity];
    }

    public CircullarArray() {
        this(DEFAULT_CAPACITY);
    }

    // Size & state
    public int size() {
        return total;
    }

    public boolean empty() {
        return total == 0;
    }

    public boolean full() {
        return total == data.length;
    }

    // Add element (enqueue)
    public void insert(E value) {
        if (full()) {
            throw new NoSuchElementException("Array is full");
        }

        if (exists(value)) {
            System.out.println("Duplicate value not allowed");
            return;
        }

        data[end] = value;
        end = (end + 1) % data.length;
        total++;
    }

    // Remove front element (dequeue)
    public E delete() {
        if (empty()) {
            throw new NoSuchElementException("Array is empty");
        }

        E removedValue = data[start];
        data[start] = null;
        start = (start + 1) % data.length;
        total--;

        return removedValue;
    }

    // View first element
    public E peek() {
        if (empty()) {
            throw new NoSuchElementException("Array is empty");
        }
        return data[start];
    }

    // Search element
    public void find(E key) {
        int pos = start;

        for (int i = 0; i < total; i++) {
            if (data[pos] == key) {
                System.out.println("Element found at index: " + pos);
                return;
            }
            pos = (pos + 1) % data.length;
        }

        System.out.println("Element not found");
    }

    // Display elements
    public void show() {
        if (empty()) {
            throw new NoSuchElementException("Array is empty");
        }

        int pos = start;
        for (int i = 0; i < total; i++) {
            System.out.print(data[pos] + " ");
            pos = (pos + 1) % data.length;
        }
        System.out.println();
    }

    // Check duplicates
    private boolean exists(E value) {
        int pos = start;

        for (int i = 0; i < total; i++) {
            if (data[pos] == value) {
                return true;
            }
            pos = (pos + 1) % data.length;
        }
        return false;
    }
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter the Queue Array Size: ");
        int cap = input.nextInt();

        CircullarArray<Integer> queue = new CircullarArray<>(cap);

        queue.insert(10);
        queue.insert(20);
        queue.insert(30);

        System.out.println("Queue contents:");
        queue.show();

        System.out.println("Queue size: " + queue.size());

        queue.delete();

        queue.find(20);

        System.out.println("Queue after delete:");
        queue.show();
    }
}
