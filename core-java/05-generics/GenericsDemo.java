// GenericsDemo.java — generic class, bounded generic method, wildcard (PECS).
import java.util.List;

public class GenericsDemo {
    // generic class
    static final class Box<T> {
        private T value;
        Box(T value) { this.value = value; }
        T get() { return value; }
        void set(T v) { value = v; }
    }

    // bounded generic method: T must be Comparable<T>
    static <T extends Comparable<T>> T max(T a, T b) {
        return a.compareTo(b) >= 0 ? a : b;
    }

    // wildcard: read Numbers out of any List of a Number subtype ("producer extends")
    static double sum(List<? extends Number> nums) {
        double s = 0;
        for (Number n : nums) s += n.doubleValue();
        return s;
    }

    public static void main(String[] args) {
        Box<String> b = new Box<>("hello");        // diamond <> infers the type
        System.out.println("box: " + b.get());

        System.out.println("max(3,7)     = " + max(3, 7));
        System.out.println("max(a,\"bcd\") = " + max("a", "bcd"));

        System.out.println("sum ints     = " + sum(List.of(1, 2, 3)));
        System.out.println("sum doubles  = " + sum(List.of(1.5, 2.5)));

        // Erasure reminder: you canNOT do `new T()`, `new T[n]`, or `x instanceof T`.
    }
}
