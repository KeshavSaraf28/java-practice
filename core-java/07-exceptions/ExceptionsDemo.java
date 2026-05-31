// ExceptionsDemo.java — checked vs unchecked, multi-catch, try-with-resources (RAII stand-in).
public class ExceptionsDemo {
    // A resource: close() runs automatically at the end of a try-with-resources block.
    static final class Resource implements AutoCloseable {
        final String name;
        Resource(String name) { this.name = name; System.out.println("open " + name); }
        void use() { System.out.println("use " + name); }
        @Override public void close() { System.out.println("close " + name); }
    }

    // A custom CHECKED exception (must be declared or caught).
    static final class ParseFailed extends Exception {
        ParseFailed(String msg, Throwable cause) { super(msg, cause); }
    }

    static int parse(String s) throws ParseFailed {
        try {
            return Integer.parseInt(s);
        } catch (NumberFormatException e) {             // unchecked (RuntimeException)
            throw new ParseFailed("bad int: " + s, e);  // wrap, keep the cause
        }
    }

    public static void main(String[] args) {
        // try-with-resources closes in REVERSE order, even if the body throws.
        try (var a = new Resource("A"); var b = new Resource("B")) {
            a.use(); b.use();
        }

        for (String s : new String[]{"42", "oops"}) {
            try {
                System.out.println("parsed " + parse(s));
            } catch (ParseFailed e) {
                System.out.println("caught: " + e.getMessage() + " | cause: " + e.getCause());
            } finally {
                System.out.println("  finally always runs for \"" + s + "\"");
            }
        }
    }
}
