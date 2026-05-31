# C++ → Java — master quick reference

Your mental "translation table." Skim before each module; extend it as you hit surprises.
Deeper dives live in the numbered cheatsheets next to this one.

---

## Mental model shifts (read once, internalize)

| C++ | Java |
|---|---|
| Objects are **values**; you choose stack/heap, `*`/`&`/`shared_ptr` | Objects are **always references** on the heap; primitives are values. No `*`, `&`, `->` |
| `new` + `delete` / RAII destructors | `new` only; **garbage collector** frees memory. Deterministic cleanup = try-with-resources |
| Compile + **link** to native machine code | Compile to **bytecode** (`.class`); JVM runs it (JIT to native at runtime) |
| Headers + `.cpp`, `#include` | No headers. One `.java` → `.class`; `import` names, `package` = folder |
| Multiple inheritance, `friend`, operator overloading | None of these. Multiple **interfaces** instead; methods like `equals`/`compareTo` |
| `const` everywhere | `final` (can't reassign) — shallower than `const`; no `const` methods |
| Templates → **monomorphized** per type | Generics → **type-erased**; one class, compile-time checks only |
| `std::optional`, raw `nullptr` | `Optional<T>`; `null` exists but avoid it; NPE is the classic bug |

---

## Syntax at a glance

| Task | C++ | Java |
|---|---|---|
| Entry point | `int main()` | `public static void main(String[] args)` |
| Print line | `std::cout << x << "\n";` | `System.out.println(x);` |
| Formatted | `printf("%d\n", x);` | `System.out.printf("%d%n", x);` |
| Const value | `const int N = 10;` | `final int N = 10;` |
| Type inference | `auto x = f();` | `var x = f();` (locals only) |
| Fixed-size array | `int a[10];` / `std::array` | `int[] a = new int[10];` (`a.length`) |
| Range-for | `for (auto x : v)` | `for (var x : list)` |
| Null | `nullptr` | `null` |
| Cast | `static_cast<T>(x)` | `(T) x` |
| Namespace/scope | `ns::name` | `package.Class.name` / `import` |
| String build | `std::string s; s += ...` | `StringBuilder sb; sb.append(...)` |

---

## Containers: STL → Collections (full table in `04-collections-vs-stl.md`)

| STL | Java | Notes |
|---|---|---|
| `std::vector<T>` | `ArrayList<T>` | `add/get/set/size`; `List<T>` interface |
| `std::array` / `T[]` | `T[]` | fixed size, `.length` |
| `std::deque` | `ArrayDeque<T>` | use as **stack** (`push/pop`) and **queue** (`offer/poll`) |
| `std::stack` | `ArrayDeque<T>` | prefer over legacy `Stack` |
| `std::queue` | `ArrayDeque<T>` / `LinkedList<T>` | |
| `std::priority_queue` | `PriorityQueue<T>` | min-heap by default (opposite of C++!) |
| `std::map` (ordered) | `TreeMap<K,V>` | red-black tree |
| `std::unordered_map` | `HashMap<K,V>` | `getOrDefault`, `computeIfAbsent`, `merge` |
| `std::set` | `TreeSet<T>` | ordered |
| `std::unordered_set` | `HashSet<T>` | |
| `std::pair` | `Map.Entry` / a `record` / array | no first-class pair; make a record |
| `std::sort(v.begin(), v.end())` | `Collections.sort(list)` / `list.sort(cmp)` / `Arrays.sort(a)` | |
| custom comparator | `Comparator.comparing(...)` | `.reversed()`, `.thenComparing(...)` |

> ⚠️ **`PriorityQueue` is a MIN-heap by default** in Java; C++ `priority_queue` is a max-heap.
> For a max-heap: `new PriorityQueue<>(Comparator.reverseOrder())`.

---

## Equality, ordering, hashing

| Intent | C++ | Java |
|---|---|---|
| Are these the *same object*? | `&a == &b` | `a == b` |
| Are these *equal in value*? | `a == b` (via `operator==`) | `a.equals(b)` |
| Ordering for sort/`TreeMap` | `operator<` | implement `Comparable<T>.compareTo` **or** pass a `Comparator` |
| Hashing for hash maps | `std::hash<T>` | override `hashCode()` (and keep it consistent with `equals`) |

> Override **`equals` and `hashCode` together**, or hash-based collections misbehave.
> `record`s generate all three for you.

---

## Memory & lifetime

| C++ | Java |
|---|---|
| `delete p;` | nothing — GC reclaims unreachable objects |
| RAII (`~T()` releases file/lock) | `try (var r = open()) { ... }` — `r.close()` runs automatically (`AutoCloseable`) |
| move semantics, `std::move` | n/a — references are cheap to copy; no moves |
| dangling pointer / use-after-free | can't happen; worst case is `NullPointerException` |

---

## Exceptions (full dive in `05-exceptions-and-resources.md`)

| C++ | Java |
|---|---|
| `throw std::runtime_error("x")` | `throw new RuntimeException("x")` |
| `try { } catch (const E& e) { }` | `try { } catch (E e) { }` |
| no `finally` | `finally { }` always runs |
| all exceptions unchecked | **checked** (must declare `throws` or catch) vs **unchecked** (`RuntimeException`) |

---

## Gotchas that bite C++ devs

- **Integer division & overflow**: `int` math wraps silently; `5/2 == 2`; use `long` or `Math.*` carefully.
- **`==` on boxed `Integer`**: `Integer a=1000, b=1000; a==b` is **false** (different objects). Use `.equals` or unbox.
- **Strings are immutable**: `s += x` in a loop is O(n²)-ish; use `StringBuilder`.
- **`char` is 16-bit UTF-16**, not a byte. `byte` is signed 8-bit.
- **Arrays are covariant** (`Object[] o = new String[1];`) and can throw `ArrayStoreException` — generics aren't.
- **No default args / no operator overloading**: use overloaded methods / explicit methods (`add`, `multiply`).
- **No free functions**: everything is in a class; "free function" = `static` method.
- **Generics erase**: you can't do `new T()`, `new T[n]`, or `instanceof T`. Pass a `Class<T>` or a factory if needed.
- **`final` ≠ `const`**: `final List<X> l` means you can't reassign `l`, but you *can* still `l.add(...)`.

---

See also: `01-types-and-syntax` · `02-oop-and-references` · `03-generics-vs-templates` ·
`04-collections-vs-stl` · `05-exceptions-and-resources` · `06-functional-and-streams` · `07-modern-features`.
