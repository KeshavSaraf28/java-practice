package dsa.datastructures;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DynamicArrayTest {

    @Test
    void addAndGetGrowBeyondInitialCapacity() {
        var a = new DynamicArray<Integer>(2);
        for (int i = 0; i < 10; i++) a.add(i);
        assertEquals(10, a.size());
        assertEquals(0, a.get(0));
        assertEquals(9, a.get(9));
        assertTrue(a.capacity() >= 10);
    }

    @Test
    void setReturnsOldValue() {
        var a = new DynamicArray<String>();
        a.add("x");
        assertEquals("x", a.set(0, "y"));
        assertEquals("y", a.get(0));
    }

    @Test
    void removeAtShiftsTailLeft() {
        var a = new DynamicArray<Integer>();
        for (int i = 0; i < 5; i++) a.add(i);   // [0, 1, 2, 3, 4]
        assertEquals(2, a.removeAt(2));          // removes the value 2
        assertEquals(4, a.size());
        assertEquals(3, a.get(2));               // tail shifted left
    }

    @Test
    void outOfBoundsThrows() {
        var a = new DynamicArray<Integer>();
        assertThrows(IndexOutOfBoundsException.class, () -> a.get(0));
    }
}
