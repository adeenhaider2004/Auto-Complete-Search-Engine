package engine;

import java.util.ArrayList;
import java.util.List;

/**
 * SearchHistory — Singly LinkedList
 * Stores every query the user has searched for, in order.
 * New searches are added at the head (most recent first).
 */
public class SearchHistory {

    private Node<String> head;
    private int size;

    public SearchHistory() {
        head = null;
        size = 0;
    }

    /** Add a new search query at the front of the list. */
    public void addSearch(String query) {
        if (query == null || query.isBlank()) return;
        Node<String> newNode = new Node<>(query.toLowerCase().trim());
        newNode.next = head;
        head = newNode;
        size++;
    }

    /** Remove and return the most recent search (from head). */
    public String removeLatest() {
        if (head == null) return null;
        String data = head.data;
        head = head.next;
        size--;
        return data;
    }

    /** Peek at the most recent search without removing it. */
    public String peekLatest() {
        return (head != null) ? head.data : null;
    }

    /** Return all searches as a List (most recent first). */
    public List<String> getAllSearches() {
        List<String> result = new ArrayList<>();
        Node<String> current = head;
        while (current != null) {
            result.add(current.data);
            current = current.next;
        }
        return result;
    }

    /** Check if a query already exists in history. */
    public boolean contains(String query) {
        Node<String> current = head;
        while (current != null) {
            if (current.data.equalsIgnoreCase(query)) return true;
            current = current.next;
        }
        return false;
    }

    /** Clear all history. */
    public void clear() {
        head = null;
        size = 0;
    }

    public int size() { return size; }

    public boolean isEmpty() { return size == 0; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[SearchHistory] -> ");
        Node<String> current = head;
        while (current != null) {
            sb.append("\"").append(current.data).append("\"");
            if (current.next != null) sb.append(" -> ");
            current = current.next;
        }
        return sb.toString();
    }
}
