# 03 — Generics vs templates (C++ → Java)

Pairs with **ROADMAP Module 5** and `core-java/05-generics/`.

## The core difference: erasure vs monomorphization
- **C++ templates**: compiler stamps out a separate concrete class/function per type. Specialization, non-type params, `if constexpr`, duck typing.
- **Java generics**: **one** compiled class; type params are **erased** to their bounds at runtime. Pure compile-time type-checking + auto-casts.

## Consequences (things you CAN'T do)
```java
new T()         // ❌ no — type erased
new T[n]        // ❌ no — create Object[] and cast, or use a List
x instanceof T  // ❌ no — erased
class A { void f(List<String> l){} void f(List<Integer> l){} } // ❌ same erasure
```

## What you CAN do
```java
class Box<T> { private T v; T get(){return v;} void set(T x){v=x;} }
<T extends Comparable<T>> T max(T a, T b){ return a.compareTo(b) >= 0 ? a : b; }
```

## Wildcards — PECS ("Producer Extends, Consumer Super")
```java
void copy(List<? extends Number> src, List<? super Number> dst) // read from src, write to dst
```
- `? extends T` — you can **read** `T` out (producer).
- `? super T` — you can **write** `T` in (consumer).

## Gotchas
- No primitives as type args → **autoboxing** (`List<Integer>`, not `List<int>`).
- `Integer` cache: `==` on boxed ints in `[-128,127]` is true, outside is false. Use `.equals`/unbox.

## To add as you learn
- [ ] Generic methods vs generic classes
- [ ] Bounded wildcards in real APIs (`Collections.max`, `Comparator`)
- [ ] When erasure forces a `Class<T>` token or factory
