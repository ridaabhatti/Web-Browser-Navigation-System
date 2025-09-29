import java.io.Serializable;
import java.util.EmptyStackException;
import java.util.Iterator;

// Stack built with LinkedList
// Used for back/forward navigation

public class BrowserStack<T> implements Iterable<T>, Serializable {
    private static final long serialVersionUID = 1L;
    private final BrowserLinkedList<T> list = new BrowserLinkedList<>();

    // Push
    public void push(T val) {
        list.addLast(val);
    }

    // Pop
    public T pop() {
        if (list.isEmpty()) throw new EmptyStackException();
        return list.removeLast();
    }

    // Peek
    public T peek() {
        if (list.isEmpty()) throw new EmptyStackException();
        return list.peekLast();
    }

    public boolean isEmpty() { return list.isEmpty(); }
    public int size() { return list.size(); }
    public void clear() { list.clear(); }

    // Iterator for stack
    @Override
    public Iterator<T> iterator() {
        return new StackIterator<>(list.tailNode());
    }
}
