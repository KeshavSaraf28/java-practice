# 07 — Modern Java features (Java 14–21) (C++ → Java)

Pairs with **ROADMAP Modules 3, 4, 9, 10**. These are what make Java 21 feel modern — none exist in Java 8.

## records — concise immutable data
```java
record Point(int x, int y) {}
// auto: constructor, x()/y() accessors, equals, hashCode, toString
record Range(int lo, int hi) {
    Range {                                  // compact constructor: validate
        if (lo > hi) throw new IllegalArgumentException();
    }
}
```
≈ a `struct` with value semantics, generated for you.

## sealed types — closed hierarchies
```java
sealed interface Shape permits Circle, Square {}
record Circle(double r) implements Shape {}
record Square(double s) implements Shape {}
```

## switch expressions + pattern matching
```java
double area = switch (shape) {
    case Circle c -> Math.PI * c.r() * c.r();
    case Square s -> s.s() * s.s();
};   // exhaustive because Shape is sealed — no default needed
```

## instanceof pattern, var, text blocks
```java
if (obj instanceof String s && !s.isEmpty()) { use(s); }
var list = new ArrayList<String>();
String json = """
    {"a": 1}""";
```

## virtual threads (Java 21 headline)
```java
Thread.startVirtualThread(() -> doWork());
try (var pool = Executors.newVirtualThreadPerTaskExecutor()) {
    pool.submit(task);   // cheap to spawn millions; great for I/O-bound work
}
```

## To add as you learn
- [ ] Record deconstruction patterns in `switch`
- [ ] `sealed` + exhaustiveness in real modelling
- [ ] When virtual threads help (I/O) vs not (CPU-bound)
