# 05 — Exceptions & resources (C++ → Java)

Pairs with **ROADMAP Module 7** and `core-java/07-exceptions/`.

## Hierarchy
```
Throwable
├── Error            (don't catch: OutOfMemoryError, ...)
└── Exception        (checked)
    └── RuntimeException   (unchecked: NPE, IllegalArgument, IndexOutOfBounds, ...)
```

## Checked vs unchecked (no C++ equivalent)
- **Checked** (`extends Exception`): compiler forces you to `catch` or declare `throws`. Use for recoverable, expected failure (I/O, parsing).
- **Unchecked** (`extends RuntimeException`): programming errors / unrecoverable. No declaration needed.

```java
try {
    risky();
} catch (IOException | SQLException e) {   // multi-catch
    log(e);
    throw new AppException("failed", e);    // wrap with cause
} finally {
    // always runs (C++ has no finally)
}
```

## try-with-resources = RAII stand-in
```java
try (var in = Files.newBufferedReader(path);
     var out = Files.newBufferedWriter(other)) {
    ...
}   // in.close() and out.close() run automatically, even on exception
```
Any class implementing `AutoCloseable` works here.

## Best practices
- Don't swallow (`catch (Exception e) {}`) — at least log and rethrow.
- Throw the most specific type; include context in the message.
- Prefer unchecked for invariant violations; validate early with `Objects.requireNonNull` / `IllegalArgumentException`.

## To add as you learn
- [ ] Custom exception design
- [ ] When to translate checked → unchecked at layer boundaries
