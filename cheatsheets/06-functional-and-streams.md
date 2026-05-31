# 06 — Functional Java & streams (C++ → Java)

Pairs with **ROADMAP Module 8** and `core-java/08-functional-streams/`.

## Lambdas & functional interfaces
A lambda is an instance of a single-abstract-method interface.
| Interface | Shape | C++ analog |
|---|---|---|
| `Supplier<T>` | `() -> T` | `function<T()>` |
| `Consumer<T>` | `T -> void` | `function<void(T)>` |
| `Function<T,R>` | `T -> R` | `function<R(T)>` |
| `Predicate<T>` | `T -> boolean` | `function<bool(T)>` |
| `BiFunction<A,B,R>` | `(A,B) -> R` | `function<R(A,B)>` |

```java
Function<Integer,Integer> sq = x -> x * x;
Predicate<String> nonEmpty = s -> !s.isEmpty();
list.forEach(System.out::println);     // method reference
```

## Streams (≈ ranges / `<algorithm>` pipelines)
```java
List<String> names = people.stream()
    .filter(p -> p.age() >= 18)
    .map(Person::name)
    .sorted()
    .toList();                          // Java 16+

int sum = nums.stream().mapToInt(Integer::intValue).sum();

Map<Dept,List<Person>> byDept =
    people.stream().collect(Collectors.groupingBy(Person::dept));
```

## Optional (≈ std::optional)
```java
Optional<User> u = repo.find(id);
String name = u.map(User::name).orElse("anon");
u.ifPresent(this::process);
```

## When NOT to stream
- Hot inner loops / tight DSA code: a plain `for` is clearer and faster. Streams shine for
  readable data transformations, not micro-optimized algorithms.

## To add as you learn
- [ ] `Collectors.toMap/joining/partitioningBy`
- [ ] `reduce` vs specialized terminal ops
- [ ] `IntStream.range`, `flatMap`, lazy evaluation pitfalls
