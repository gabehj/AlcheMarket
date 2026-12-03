import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * A singly linked FIFO queue that rejects {@code null} entries.
 *
 * @param <T> element type
 */
public class LinkedQueue<T> {
    private static class Node<T> {
        private final T value;
        private Node<T> next;

        Node(T value) {
            this.value = value;
        }
    }

    private Node<T> head;
    private Node<T> tail;

    /**
     * Creates an empty queue.
     */
    public LinkedQueue() {
    }

    /**
     * Adds a non-null value to the back of the queue.
     *
     * @param value value to enqueue
     * @throws IllegalArgumentException if {@code value} is {@code null}
     */
    public void enqueue(T value) {
        if (value == null) {
            throw new IllegalArgumentException("A queue entry cannot be null.");
        }
        Node<T> node = new Node<>(value);
        if (isEmpty()) {
            head = node;
        }
        else {
            tail.next = node;
        }
        tail = node;
    }

    /**
     * Removes and returns the value at the front of the queue.
     *
     * @return front value
     * @throws java.util.NoSuchElementException if the queue is empty
     */
    public T dequeue() {
        T value = peek();
        head = head.next;
        if (isEmpty()) {
            tail = null;
        }
        return value;
    }

    /**
     * Gets the front value without removing it.
     *
     * @return front value
     * @throws java.util.NoSuchElementException if the queue is empty
     */
    public T peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("The queue is empty.");
        }
        return head.value;
    }

    /**
     * Reports whether the queue contains no values.
     *
     * @return {@code true} if empty
     */
    public boolean isEmpty() {
        return head == null;
    }

    /**
     * Gets an immutable snapshot of the queue in FIFO order.
     *
     * @return queue contents as an immutable list
     */
    public List<T> snapshot() {
        List<T> entries = new ArrayList<>();
        for (Node<T> node = head; node != null; node = node.next) {
            entries.add(node.value);
        }
        return List.copyOf(entries);
    }
}

