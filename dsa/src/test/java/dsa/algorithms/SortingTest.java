package dsa.algorithms;

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.Random;
import static org.junit.jupiter.api.Assertions.*;

class SortingTest {

    @Test
    void mergeSortMatchesReference() {
        int[] a = {5, 3, 8, 1, 9, 2, 7};
        int[] expected = a.clone();
        Arrays.sort(expected);
        Sorting.mergeSort(a);
        assertArrayEquals(expected, a);
    }

    @Test
    void quickSortMatchesReference() {
        int[] a = {5, 3, 8, 1, 9, 2, 7};
        int[] expected = a.clone();
        Arrays.sort(expected);
        Sorting.quickSort(a);
        assertArrayEquals(expected, a);
    }

    @Test
    void randomizedAgainstArraysSort() {
        var rnd = new Random(42);
        for (int trial = 0; trial < 50; trial++) {
            int[] base = rnd.ints(rnd.nextInt(100), -1000, 1000).toArray();
            int[] expected = base.clone();
            Arrays.sort(expected);

            int[] m = base.clone();
            Sorting.mergeSort(m);
            assertArrayEquals(expected, m);

            int[] q = base.clone();
            Sorting.quickSort(q);
            assertArrayEquals(expected, q);
        }
    }

    @Test
    void handlesEmptyAndSingle() {
        int[] empty = {};
        Sorting.mergeSort(empty);
        assertArrayEquals(new int[]{}, empty);

        int[] one = {42};
        Sorting.quickSort(one);
        assertArrayEquals(new int[]{42}, one);
    }
}
