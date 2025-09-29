import java.io.Serializable;
import java.util.Iterator;
import java.util.NoSuchElementException;

// Queue  built with circular array
// Used for browsing history 

public class BrowserQueue<T> implements Iterable<T>, Serializable {
    private static final long serialVersionUID = 1L;

    // Underlying data structure 
    private final BrowserArrayList<T> arr = new BrowserArrayList<>();

    // Enqueue, O(1)
    public void enqueue(T val) {
        arr.addLast(val);
    }

    // Dequeue, O(1)
    public T dequeue() {
        if (arr.isEmpty()) throw new NoSuchElementException("empty");
        return arr.removeFirst();
    }

    // Check if queue is empty, O(1)
    public boolean isEmpty() { return arr.isEmpty(); }

    // Return number of elements in  queue, O(1)
    public int size() { return arr.size(); }

    // Clear all elements from  queue, O(n)
    public void clear() { arr.clear(); }

    // Iterator for queue
    @Override
    public Iterator<T> iterator() { return arr.iterator(); }
}
