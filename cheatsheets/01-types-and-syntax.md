# 01 — Types & basic syntax (C++ → Java)

Pairs with **ROADMAP Module 1** and `core-java/01-basics/`.

## Primitives (sizes fixed by the spec — no platform variance)
| Java | bits | C++ rough equivalent |
|---|---|---|
| `byte` | 8 (signed) | `int8_t` |
| `short` | 16 | `int16_t` |
| `int` | 32 | `int32_t` |
| `long` | 64 | `int64_t` (`long`/`long long`) |
| `float` | 32 | `float` |
| `double` | 64 | `double` |
| `char` | 16 (UTF-16, **unsigned**) | not `char`! closer to `char16_t` |
| `boolean` | — | `bool` |

- **No `unsigned`** integer types (other than `char`). Overflow **wraps** silently.
- Wrappers (boxed): `Integer`, `Long`, `Double`, `Boolean`, ... used by generics/collections.

## Snippets
```java
var n = 10;                       // auto -> var (locals only)
final int MAX = 100;              // const-ish (no reassignment)
int[] a = new int[n];            // a.length, default-initialized to 0
int[] b = {1, 2, 3};
for (int x : b) System.out.println(x);

String s = "hi";                  // immutable
var sb = new StringBuilder();     // use this to build strings in loops
sb.append("a").append(1);

String text = """
    multi-line
    text block""";               // Java 15+
```

## To add as you learn
- [ ] `Scanner`/`BufferedReader` input patterns
- [ ] `Math`, integer vs floating division, casting rules
- [ ] `String` methods you reach for (`split`, `substring`, `strip`, `repeat`, `chars()`)
- [ ] 2D array idioms
