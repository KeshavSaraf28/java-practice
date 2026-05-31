// RecordsAndEnums.java — records (immutable data), rich enums, switch expression.
public class RecordsAndEnums {
    // record: compiler generates constructor, accessors, equals, hashCode, toString.
    record Point(int x, int y) {
        Point {  // compact constructor — validate before fields are assigned
            if (x < 0 || y < 0) throw new IllegalArgumentException("non-negative only");
        }
        double distFromOrigin() { return Math.hypot(x, y); }
    }

    // Rich enum: constructors, fields, methods — far beyond a C++ enum.
    enum Planet {
        EARTH(5.97e24, 6.37e6),
        MARS(6.42e23, 3.39e6);
        final double mass, radius;
        Planet(double mass, double radius) { this.mass = mass; this.radius = radius; }
        double gravity() { return 6.674e-11 * mass / (radius * radius); }
    }

    public static void main(String[] args) {
        var p = new Point(3, 4);
        System.out.println(p + " dist=" + p.distFromOrigin());     // toString() auto
        System.out.println("equal? " + p.equals(new Point(3, 4))); // equals() auto -> true

        for (Planet pl : Planet.values())
            System.out.printf("%s gravity=%.2f%n", pl, pl.gravity());

        // switch EXPRESSION (arrow form, returns a value):
        Planet target = Planet.MARS;
        String note = switch (target) {
            case EARTH -> "home";
            case MARS  -> "red";
        };
        System.out.println(target + " -> " + note);
    }
}
