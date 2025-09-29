import java.io.Serializable;
import java.util.Iterator;
import java.util.NoSuchElementException;

// Doubly linked list class
// Used to build Stack

public class BrowserLinkedList<T> implements Iterable<T>, Serializable {
    private static final long serialVersionUID = 1L;

    // Node structure for the linked list
    static final class Node<T> implements Serializable {
        private static final long serialVersionUID = 1L;
        T data;
        Node<T> prev, next;
        Node(T d) { this.data = d; }
    }

    private Node<T> head; // First node
    private Node<T> tail; // Last node
    private int size;     // Number of elements

    // Add a new node at the end
    public void addLast(T val) {
        Node<T> n = new Node<>(val);
        if (tail == null) {
            head = tail = n;
        } else {
            tail.next = n;
            n.prev = tail;
            tail = n;
        }
        size++;
    }

    // Remove node from the end
    public T removeLast() {
        if (tail == null) throw new NoSuchElementException("empty");
        T v = tail.data;
        tail = tail.prev;
        if (tail == null) head = null;
        else tail.next = null;
        size--;
        return v;
    }

    // Look at last node without removing
    public T peekLast() {
        if (tail == null) throw new NoSuchElementException("empty");
        return tail.data;
    }

    // Return the last node 
    public Node<T> tailNode() { return tail; }
    public int size() { return size; }
    public boolean isEmpty() { return size == 0; }
    public void clear() { head = tail = null; size = 0; }

    // Allow iteration through list
    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            Node<T> cur = head;
            @Override public boolean hasNext() { return cur != null; }
            @Override public T next() {
                if (cur == null) throw new NoSuchElementException();
                T v = cur.data;
                cur = cur.next;
                return v;
            }
        };
    }
}
