package dsa.datastructures;

import java.util.Arrays;
import java.util.NoSuchElementException;

/**
 * A growable array (like std::vector / java.util.ArrayList), implemented from scratch.
 *
 * Teaching notes vs C++:
 *  - Backing store is Object[] because generics are erased — you cannot write `new T[]`.
 *  - There is no manual delete; the GC reclaims memory. We null out removed slots so the
 *    GC can collect objects we no longer reference (avoids a subtle "loitering" leak).
 */
public class DynamicArray<T> {
    private Object[] data;
    private int size;

    public DynamicArray() { this(8); }

    public DynamicArray(int capacity) {
        data = new Object[Math.max(1, capacity)];
    }

    public int size()        { return size; }
    public boolean isEmpty() { return size == 0; }
    public int capacity()    { return data.length; }

    public void add(T value) {
        ensureCapacity(size + 1);
        data[size++] = value;
    }

    @SuppressWarnings("unchecked")
    public T get(int index) {
        checkIndex(index);
        return (T) data[index];
    }

    /** Replaces the element at index, returning the previous value. */
    @SuppressWarnings("unchecked")
    public T set(int index, T value) {
        checkIndex(index);
        T old = (T) data[index];
        data[index] = value;
        return old;
    }

    /** Removes and returns the element at index, shifting the tail left. O(n). */
    @SuppressWarnings("unchecked")
    public T removeAt(int index) {
        checkIndex(index);
        T removed = (T) data[index];
        int numMoved = size - index - 1;
        if (numMoved > 0) System.arraycopy(data, index + 1, data, index, numMoved);
        data[--size] = null;   // release reference for GC
        return removed;
    }

    public T removeLast() {
        if (isEmpty()) throw new NoSuchElementException("empty");
        return removeAt(size - 1);
    }

    private void ensureCapacity(int min) {
        if (min <= data.length) return;
        int newCap = Math.max(data.length * 2, min);   // amortized O(1) growth
        data = Arrays.copyOf(data, newCap);
    }

    private void checkIndex(int index) {
        if (index < 0 || index >= size)
            throw new IndexOutOfBoundsException("index " + index + ", size " + size);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < size; i++) {
            if (i > 0) sb.append(", ");
            sb.append(data[i]);
        }
        return sb.append("]").toString();
    }
}
