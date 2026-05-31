# Roadmap — C++ → Modern Java + DSA

Work top to bottom. Each module is framed for someone who **already knows the concept in C++** —
the goal is the Java *spelling* and idiom. Tick boxes as you go; log each in
[`progress-tracker.csv`](progress-tracker.csv) and revise per [`REVISION.md`](REVISION.md).

**Pace:** Self-paced. With your background, **Phase A ≈ 8–10 weeks** part-time (syntax modules fly;
generics, collections, streams, and DSA need the most reps). Phases B and C are open-ended and
start once Phase A is mostly "done" in the tracker.

Legend: 🟦 concept drills live in `core-java/` · 🟥 practice lives in `dsa/`

---

## PHASE A — Core + Modern Java fluency + DSA  *(main focus)*

### Module 0 — Setup & toolchain  🟦
- [ ] Confirm `sdk env` gives Java 21 in the repo; system terminal stays Java 8 (see README §0)
- [ ] Run a file: `./tools/run.sh core-java/01-basics/Fibonacci.java`
- [ ] Run the DSA tests: `cd dsa && JAVA_HOME=$HOME/.sdkman/candidates/java/21.0.11-tem mvn test`
- [ ] Skim the JVM model: source `.java` → `javac` → **bytecode** `.class` → JVM (JIT). No linker, no headers.
- [ ] Understand `classpath`, packages = folders, `public class` per file (for normal compilation).

### Module 1 — Types & basic syntax  🟦 `core-java/01-basics`
> C++ contrasts: no `unsigned`; fixed sizes everywhere; `char` is 16-bit UTF-16; `String` is immutable; arrays know their `.length`.
- [ ] Primitives: `byte short int long float double boolean char` (sizes are fixed by the spec)
- [ ] No unsigned ints (except `char`); integer overflow wraps; `/` vs `%`; `Math` utilities
- [ ] `var` (local type inference) — like `auto`, but locals only
- [ ] `String` immutability, `StringBuilder` (≈ building a `std::string` without realloc churn), text blocks `"""..."""`
- [ ] Arrays: `int[] a = new int[n];`, `a.length`, `Arrays.toString`, `Arrays.fill`, 2D arrays
- [ ] `System.out.println`, `printf`, `Scanner` for input
- [ ] Control flow (same as C++) + the enhanced `for` (`for (int x : a)`)
- 🟦 Drills: `HelloTypes.java`, `Fibonacci.java` (migrated from your first file)

### Module 2 — OOP the Java way  🟦 `core-java/02-oop`
> C++ contrasts: everything lives in a class; objects are **references** (like `T*`/`shared_ptr`), never values; no destructors; no operator overloading; no `friend`.
- [ ] References vs pointers: assignment copies the reference; there's no `.` vs `->`; `null` is the only "null pointer"
- [ ] `==` compares references; **`.equals()`** compares contents — override `equals` + `hashCode` together
- [ ] `toString()` (≈ `operator<<`), `Objects.equals/hash/requireNonNull`
- [ ] Access: `public/protected/private` + package-private (no modifier); `final` (≈ `const`-ish for fields/refs)
- [ ] `static` members; `this`; constructor chaining with `this(...)`
- [ ] No destructors → garbage collection; deterministic cleanup via `AutoCloseable` + try-with-resources (Module 7)
- [ ] Nested types: static nested, inner (non-static), local, anonymous classes
- 🟦 Drill: `ReferencesVsPointers.java`

### Module 3 — Inheritance & interfaces  🟦 `core-java/03-inheritance-interfaces`
> C++ contrasts: single class inheritance only; multiple inheritance via **interfaces**; everything (non-`final`) is virtual by default.
- [ ] `extends`, `super(...)`, `@Override`; methods are virtual unless `final`/`static`/`private`
- [ ] `abstract` classes & methods
- [ ] `interface` = pure abstract API; `default` and `static` methods on interfaces; a class `implements` many
- [ ] `instanceof` + pattern variable: `if (o instanceof String s) {...}`
- [ ] `sealed` / `permits` — restrict who can extend (no C++ equivalent; great with switch)
- [ ] `Object` is the universal base; covariant returns
- 🟦 Drill: `ShapesDemo.java`

### Module 4 — Enums & records  🟦 `core-java/04-enums-records`
> C++ contrasts: enums are full classes (can have fields/methods); records are concise immutable data carriers (≈ a `struct` + value semantics, generated automatically).
- [ ] Rich `enum` (constructors, fields, methods, per-constant bodies); `values()`, `valueOf`, `EnumMap/EnumSet`
- [ ] `record Point(int x, int y) {}` — auto constructor/accessors/`equals`/`hashCode`/`toString`; compact constructors for validation
- [ ] Pattern matching in `switch` (incl. record deconstruction) + exhaustiveness with `sealed`
- 🟦 Drill: `RecordsAndEnums.java`

### Module 5 — Generics vs templates  🟦 `core-java/05-generics`  *(DSA starts here)*
> C++ contrasts: generics are **type-erased** (one compiled class, checked at compile time), not monomorphized templates. No specialization, no non-type params, no primitives as type args.
- [ ] `class Box<T>`, generic methods `<T> T id(T x)`, bounds `<T extends Comparable<T>>`
- [ ] Wildcards: `? extends T` (producer) / `? super T` (consumer) — PECS
- [ ] Erasure consequences: no `new T[]`, no `T.class`, no overloads differing only by type arg
- [ ] Autoboxing & the `Integer` cache pitfall (`==` on boxed values)
- 🟦 Drill: `GenericsDemo.java`

### Module 6 — Collections Framework vs STL  🟦 `core-java/06-collections`
> The single biggest day-to-day mapping from STL. (Full table in `cheatsheets/04-collections-vs-stl.md`.)
- [ ] `List`: `ArrayList` (≈ `vector`), `LinkedList`; `Set`: `HashSet`/`LinkedHashSet`/`TreeSet` (≈ `unordered_set`/`set`)
- [ ] `Map`: `HashMap`/`LinkedHashMap`/`TreeMap` (≈ `unordered_map`/`map`); `getOrDefault`, `computeIfAbsent`, `merge`
- [ ] `ArrayDeque` as **stack and queue** (prefer over `Stack`/`LinkedList`); `PriorityQueue` (binary heap)
- [ ] `Comparable` vs `Comparator` (≈ `operator<` vs custom comparator); `Comparator.comparing(...).thenComparing(...)`
- [ ] `Iterator`, fail-fast behaviour, `Collections`/`Arrays` utility methods
- 🟦 Drill: `CollectionsTour.java`

### Module 7 — Exceptions & resources  🟦 `core-java/07-exceptions`
> C++ contrasts: **checked** exceptions must be declared/handled; `finally` exists; RAII → try-with-resources.
- [ ] `try/catch/finally`, multi-catch, exception hierarchy (`Throwable` → `Error`/`Exception` → `RuntimeException`)
- [ ] Checked vs unchecked: when to use which; `throws` clauses
- [ ] try-with-resources + `AutoCloseable` (deterministic cleanup, the RAII stand-in)
- [ ] Custom exceptions; wrapping/chaining (`cause`); best practices (don't swallow, fail loud)
- 🟦 Drill: `ExceptionsDemo.java`

### Module 8 — Functional Java  🟦 `core-java/08-functional-streams`
> C++ contrasts: lambdas + `<functional>` + ranges → functional interfaces + Streams; `std::optional` → `Optional`.
- [ ] Lambdas & functional interfaces (`Function`, `Predicate`, `Consumer`, `Supplier`, `BiFunction`, ...)
- [ ] Method references (`String::length`, `System.out::println`)
- [ ] Streams: `map/filter/reduce/sorted/distinct/limit`, `collect(Collectors.toList/groupingBy/joining)`
- [ ] `Optional` (avoid `null`); `IntStream`/`range`; lazy evaluation & when *not* to use streams (hot loops)
- 🟦 Drill: `StreamsDemo.java`

### Module 9 — Modern syntax round-up  🟦 `core-java/09-modern-syntax`
- [ ] `switch` **expressions** (`->`, `yield`) and pattern matching switch
- [ ] Text blocks; enhanced `instanceof`; `var` in `for`/lambdas
- [ ] Quick tour of handy modern APIs (`List.of`, `Map.of`, `Stream.toList`, `String.repeat/strip/lines`)
- 🟦 Drill: `ModernSyntaxDemo.java`

### Module 10 — Concurrency intro  🟦 `core-java/10-concurrency-intro`
> A teaser; deepened in Phase C.
- [ ] `Thread`/`Runnable`, `start` vs `run`, `join`
- [ ] `synchronized`, race conditions, `volatile` (just the idea)
- [ ] `ExecutorService` overview; **virtual threads** (`Thread.ofVirtual`) — the headline Java 21 feature
- 🟦 Drill: `ThreadsDemo.java`

### 🟥 DSA track (run in parallel from Module 5 onward) — in `dsa/`
Do each topic twice: **(a)** implement the structure from scratch, **(b)** solve a few problems using
the idiomatic Collections. Every item gets a JUnit test. (Checklists live in the `dsa/.../README.md`s.)
- [ ] **Data structures:** DynamicArray ✅(seed), LinkedList, Stack, Queue/Deque, HashMap (open addressing or chaining), BST, Min/Max Heap, Trie, Union-Find, Graph (adjacency list)
- [ ] **Algorithms:** Sorting ✅(seed: merge/quick), Binary Search, Two Pointers, Sliding Window, Prefix Sum, Recursion/Backtracking, Greedy, DP (1D/2D), Graph traversal (BFS/DFS), Topological sort, Dijkstra
- [ ] **Problems:** pattern-grouped (`problems/twopointers`, `/slidingwindow`, `/dp`, ...). TwoSumSorted ✅(seed). Aim ~3–5 per pattern.

---

## PHASE B — Backend track  *(scaffolded later, after Phase A is mostly done)*
- [ ] Build tools deep-dive (Maven lifecycle, dependencies, multi-module) and a peek at Gradle
- [ ] Spring Boot fundamentals (DI/IoC, beans, configuration)
- [ ] REST APIs (controllers, status codes, validation), JSON with Jackson
- [ ] Persistence: JDBC → JPA/Hibernate, transactions
- [ ] Testing: JUnit 5 + Mockito + Testcontainers; layered architecture
- [ ] Capstone: a small CRUD service with tests

## PHASE C — Systems depth  *(scaffolded later)*
- [ ] Java Memory Model; `synchronized`/`Lock`/`Atomic*`; `java.util.concurrent` collections
- [ ] `ExecutorService`, `CompletableFuture`; **virtual threads** + structured concurrency in depth
- [ ] JVM internals: GC algorithms, JIT, escape analysis; profiling; **JMH** microbenchmarks
- [ ] Advanced generics, annotations & reflection, JPMS modules, NIO

---

When you finish a module, update the tracker and schedule its first review for **tomorrow**.
See [`REVISION.md`](REVISION.md).
