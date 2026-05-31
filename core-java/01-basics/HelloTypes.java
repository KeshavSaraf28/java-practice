// HelloTypes.java — primitives, var, arrays, String vs StringBuilder, enhanced for, overflow.
import java.util.Arrays;

public class HelloTypes {
    public static void main(String[] args) {
        // Primitives have spec-fixed sizes. No 'unsigned'.
        int i = 42;
        long big = 9_000_000_000L;     // underscores allowed; 'L' makes it a long literal
        double d = 3.14;
        char c = 'A';                  // 16-bit UTF-16, NOT a byte
        boolean ok = true;
        var inferred = "var is like auto (locals only)";   // inferred type: String

        System.out.printf("i=%d big=%d d=%.2f c=%c ok=%b%n", i, big, d, c, ok);
        System.out.println(inferred);

        // Arrays know their length and are default-initialized.
        int[] a = {5, 3, 8, 1};
        System.out.println("array: " + Arrays.toString(a) + " length=" + a.length);
        int sum = 0;
        for (int x : a) sum += x;      // enhanced for-each
        System.out.println("sum=" + sum);

        // Strings are immutable; use StringBuilder in loops to avoid O(n^2) copies.
        var sb = new StringBuilder();
        for (int k = 0; k < 5; k++) sb.append(k).append(',');
        System.out.println("built: " + sb);

        // Integer overflow wraps silently (true in C++ too, but easy to forget):
        System.out.println("overflow: " + (Integer.MAX_VALUE + 1));
    }
}
