package engine;

/**
 * SearchStack — Stack (LIFO) using LinkedList internally
 * Supports "Undo Last Search" feature.
 * Every search is pushed; pressing Undo pops the last one.
 */
public class SearchStack {

    private Node<String> top;
    private int size;

    public SearchStack() {
        top = null;
        size = 0;
    }

    /** Push a query onto the stack. */
    public void push(String query) {
        if (query == null || query.isBlank()) return;
        Node<String> newNode = new Node<>(query.toLowerCase().trim());
        newNode.next = top;
        top = newNode;
        size++;
    }

    /** Pop the most recent query (undo). Returns null if empty. */
    public String pop() {
        if (isEmpty()) return null;
        String data = top.data;
        top = top.next;
        size--;
        return data;
    }

    /** Peek without removing. */
    public String peek() {
        return (top != null) ? top.data : null;
    }

    public boolean isEmpty() { return top == null; }

    public int size() { return size; }

    /** Clear the stack. */
    public void clear() {
        top = null;
        size = 0;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[Stack TOP] -> ");
        Node<String> current = top;
        while (current != null) {
            sb.append("\"").append(current.data).append("\"");
            if (current.next != null) sb.append(" -> ");
            current = current.next;
        }
        return sb.toString();
    }
}
