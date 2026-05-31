# 02 — OOP & references (C++ → Java)

Pairs with **ROADMAP Module 2** and `core-java/02-oop/`.

## The big one: references, not values
```java
int[] a = {1, 2, 3};
int[] b = a;        // b and a point to the SAME array (no copy)
b[0] = 99;          // a[0] is now 99 too
```
- No `*`, `&`, `->`. Every object variable is a reference (like a `shared_ptr` you can't dereference-copy).
- Pass-by-value of the **reference**: a method can mutate the object, but reassigning the parameter doesn't affect the caller.

## Equality
```java
"ab" == "ab"            // reference compare — DON'T rely on this
"ab".equals("ab")       // value compare — YES
Objects.equals(x, y)    // null-safe value compare
```
Override `equals` + `hashCode` **together** (or let a `record` do it).

## Members & modifiers
| Java | meaning |
|---|---|
| `public/protected/private` | as C++; plus **package-private** (no modifier) |
| `static` | class-level (no `this`) |
| `final` field | assign once |
| `final` class/method | can't subclass/override |

## No destructors
- Cleanup of files/sockets/locks → `try (var r = ...) { }` (RAII stand-in; see cheatsheet 05).

## To add as you learn
- [ ] Constructor chaining (`this(...)`, `super(...)`)
- [ ] Nested vs inner vs anonymous vs local classes (and when to use each)
- [ ] `toString` conventions; `Objects.requireNonNull` for guard clauses
