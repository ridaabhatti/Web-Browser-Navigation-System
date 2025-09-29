import java.util.Iterator;
import java.util.NoSuchElementException;

// Iterator for Stack

public class StackIterator<T> implements Iterator<T> {
    private BrowserLinkedList.Node<T> cur;

    // Start from the last node (stack top)
    public StackIterator(BrowserLinkedList.Node<T> tailNode) {
        this.cur = tailNode;
    }

    @Override
    public boolean hasNext() {
        return cur != null; // true if more elements 
    }

    @Override
    public T next() {
        if (cur == null) throw new NoSuchElementException();
        T v = cur.data;
        cur = cur.prev; // move backwards towards bottom
        return v;
    }
}
