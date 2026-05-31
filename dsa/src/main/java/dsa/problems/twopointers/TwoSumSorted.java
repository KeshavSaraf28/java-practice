package dsa.problems.twopointers;

/**
 * Two Sum II — input array is sorted ascending. Return the 0-based indices of the two
 * numbers adding up to target, or {-1, -1} if none exist.
 *
 * Two-pointer technique: O(n) time, O(1) extra space.
 */
public final class TwoSumSorted {
    private TwoSumSorted() {}

    public static int[] twoSum(int[] sorted, int target) {
        int lo = 0, hi = sorted.length - 1;
        while (lo < hi) {
            int sum = sorted[lo] + sorted[hi];
            if (sum == target) return new int[]{lo, hi};
            if (sum < target)  lo++;   // need a bigger sum
            else               hi--;   // need a smaller sum
        }
        return new int[]{-1, -1};
    }
}
