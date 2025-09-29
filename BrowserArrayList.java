import java.io.Serializable;
import java.util.Iterator;
import java.util.NoSuchElementException;

// Dynamic circular array
// Used to build Queue
 
public class BrowserArrayList<T> implements Iterable<T>, Serializable {
    private static final long serialVersionUID = 1L;

    private T[] data; // array to hold items
    private int head; // index of front element
    private int size; // number of elements

    // Constructor
    @SuppressWarnings("unchecked")
    public BrowserArrayList() {
        data = (T[]) new Object[8]; // start with capacity 8
        head = 0;
        size = 0;
    }

    private int capacity() { return data.length; }
    private int tailIndex() { return (head + size) % capacity(); }

    // Resize array if full
    private void ensureCapacity(int need) {
        if (need <= capacity()) return;
        int newCap = Math.max(capacity() * 2, need);
        @SuppressWarnings("unchecked")
        T[] nd = (T[]) new Object[newCap];
        for (int i = 0; i < size; i++) {
            nd[i] = get(i);
        }
        data = nd;
        head = 0;
    }

    // Add item at the end (enqueue)
    public void addLast(T val) {
        ensureCapacity(size + 1);
        int ti = tailIndex();
        data[ti] = val;
        size++;
    }

    // Remove item from the front (dequeue)
    public T removeFirst() {
        if (size == 0) throw new NoSuchElementException("empty");
        T v = data[head];
        data[head] = null;
        head = (head + 1) % capacity();
        size--;
        return v;
    }

    // Get item by logical index
    public T get(int logicalIndex) {
        if (logicalIndex < 0 || logicalIndex >= size) throw new IndexOutOfBoundsException();
        int idx = (head + logicalIndex) % capacity();
        return data[idx];
    }

    public int size() { return size; }
    public boolean isEmpty() { return size == 0; }

    // Clear array
    public void clear() {
        for (int i = 0; i < size; i++) {
            int idx = (head + i) % capacity();
            data[idx] = null;
        }
        head = 0;
        size = 0;
    }

    // Allow iteration through array
    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            int i = 0;
            @Override public boolean hasNext() { return i < size; }
            @Override public T next() {
                if (i >= size) throw new NoSuchElementException();
                T v = get(i);
                i++;
                return v;
            }
        };
    }
}