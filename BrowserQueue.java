import java.io.Serializable;
import java.util.Iterator;
import java.util.NoSuchElementException;

// Queue  built with circular array
// Used for browsing history 

public class BrowserQueue<T> implements Iterable<T>, Serializable {
    private static final long serialVersionUID = 1L;

    // Underlying data structure 
    private final BrowserArrayList<T> arr = new BrowserArrayList<>();

    // Enqueue
    public void enqueue(T val) {
        arr.addLast(val);
    }

    // Dequeue
    public T dequeue() {
        if (arr.isEmpty()) throw new NoSuchElementException("empty");
        return arr.removeFirst();
    }

    // Check if queue is empty
    public boolean isEmpty() { return arr.isEmpty(); }

    // Return number of elements in  queue
    public int size() { return arr.size(); }

    // Clear all elements from  queue
    public void clear() { arr.clear(); }

    // Iterator for queue
    @Override
    public Iterator<T> iterator() { return arr.iterator(); }
}
