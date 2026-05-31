// Fibonacci.java — migrated & cleaned from the original firstCode.java.
// Run from the repo root:  ./tools/run.sh core-java/01-basics/Fibonacci.java
// No 'package' line, so Java's single-file launch (`java <path>`) works directly.
public class Fibonacci {
    private final int count;

    Fibonacci(int count) {
        this.count = count;
    }

    // Prints the first `count` Fibonacci numbers.
    private void print() {
        int a = 0, b = 1;
        for (int i = 0; i < count; i++) {
            System.out.println(a);
            int next = a + b;
            a = b;
            b = next;
        }
    }

    public static void main(String[] args) {
        // C++ contrast: primitives need no 'new'; objects always do.
        Fibonacci fib = new Fibonacci(10);
        fib.print();   // the original called this twice by accident — once is enough.
    }
}
