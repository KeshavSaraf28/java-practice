package dsa.problems.twopointers;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TwoSumSortedTest {

    @Test
    void findsThePair() {
        assertArrayEquals(new int[]{0, 1}, TwoSumSorted.twoSum(new int[]{2, 7, 11, 15}, 9));
        assertArrayEquals(new int[]{1, 3}, TwoSumSorted.twoSum(new int[]{1, 3, 4, 5}, 8));
    }

    @Test
    void noPairFound() {
        assertArrayEquals(new int[]{-1, -1}, TwoSumSorted.twoSum(new int[]{1, 2, 3}, 100));
    }
}
