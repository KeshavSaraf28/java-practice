// ReferencesVsPointers.java — reference semantics, == vs equals, equals/hashCode/toString.
import java.util.Objects;

public class ReferencesVsPointers {
    // A small value-like class. In C++ you'd write operator== / operator<<; here we override.
    static final class Point {
        final int x, y;
        Point(int x, int y) { this.x = x; this.y = y; }

        @Override public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof Point p)) return false;   // instanceof pattern (Java 16+)
            return x == p.x && y == p.y;
        }
        @Override public int hashCode() { return Objects.hash(x, y); }
        @Override public String toString() { return "(" + x + "," + y + ")"; }
    }

    public static void main(String[] args) {
        int[] a = {1, 2, 3};
        int[] b = a;            // copies the REFERENCE, not the array contents
        b[0] = 99;
        System.out.println("a[0] after b[0]=99 -> " + a[0] + "   (same underlying object)");

        Point p = new Point(1, 2);
        Point q = new Point(1, 2);
        System.out.println("p == q      -> " + (p == q));        // false: different objects
        System.out.println("p.equals(q) -> " + p.equals(q));     // true: same contents
        System.out.println("p = " + p);                          // toString()

        // Boxed Integer identity trap (outside the -128..127 cache):
        Integer m = 1000, n = 1000;
        System.out.println("Integer 1000 == 1000 -> " + (m == n) + "  (use .equals!)");
    }
}
