// ShapesDemo.java — interfaces (multiple inheritance of behavior), default methods, polymorphism.
public class ShapesDemo {
    interface Shape {
        double area();
        // default methods let interfaces carry behavior (no C++ equivalent):
        default String describe() { return getClass().getSimpleName() + " area=" + area(); }
    }

    static final class Circle implements Shape {
        final double r;
        Circle(double r) { this.r = r; }
        @Override public double area() { return Math.PI * r * r; }
    }

    static final class Rectangle implements Shape {
        final double w, h;
        Rectangle(double w, double h) { this.w = w; this.h = h; }
        @Override public double area() { return w * h; }
    }

    public static void main(String[] args) {
        Shape[] shapes = { new Circle(2), new Rectangle(3, 4) };
        for (Shape s : shapes) {
            System.out.println(s.describe());      // virtual dispatch (default in Java)
            if (s instanceof Circle c) {           // instanceof pattern binds 'c'
                System.out.println("  -> a circle with r=" + c.r);
            }
        }
    }
}
