package engine;

import java.util.ArrayList;
import java.util.List;

/**
 * SearchQueue — Queue (FIFO) using LinkedList internally
 * Simulates a real-world search engine query queue.
 * Queries are enqueued as the user types, and dequeued for processing.
 */
public class SearchQueue {

    private Node<String> front;   // dequeue from here
    private Node<String> rear;    // enqueue here
    private int size;

    public SearchQueue() {
        front = null;
        rear  = null;
        size  = 0;
    }

    /** Enqueue a query at the rear. */
    public void enqueue(String query) {
        if (query == null || query.isBlank()) return;
        Node<String> newNode = new Node<>(query.toLowerCase().trim());
        if (rear == null) {
            front = rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        size++;
    }

    /** Dequeue and return the front query. Returns null if empty. */
    public String dequeue() {
        if (isEmpty()) return null;
        String data = front.data;
        front = front.next;
        if (front == null) rear = null;
        size--;
        return data;
    }

    /** Peek at the front without removing. */
    public String peek() {
        return (front != null) ? front.data : null;
    }

    /** Process and return all pending queries in order. */
    public List<String> processAll() {
        List<String> processed = new ArrayList<>();
        while (!isEmpty()) {
            processed.add(dequeue());
        }
        return processed;
    }

    public boolean isEmpty() { return front == null; }

    public int size() { return size; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[Queue FRONT] -> ");
        Node<String> current = front;
        while (current != null) {
            sb.append("\"").append(current.data).append("\"");
            if (current.next != null) sb.append(" -> ");
            current = current.next;
        }
        sb.append(" <- [REAR]");
        return sb.toString();
    }
}
