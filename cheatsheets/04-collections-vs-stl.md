# 04 — Collections Framework vs STL (C++ → Java)

Pairs with **ROADMAP Module 6** and `core-java/06-collections/`. This is the highest-traffic mapping.

## Containers
| STL | Java concrete | Java interface |
|---|---|---|
| `vector<T>` | `ArrayList<T>` | `List<T>` |
| `list<T>` | `LinkedList<T>` | `List<T>`, `Deque<T>` |
| `deque<T>` / `stack` / `queue` | `ArrayDeque<T>` | `Deque<T>` |
| `priority_queue<T>` | `PriorityQueue<T>` (**min-heap!**) | `Queue<T>` |
| `unordered_map<K,V>` | `HashMap<K,V>` | `Map<K,V>` |
| `map<K,V>` | `TreeMap<K,V>` | `SortedMap<K,V>` |
| `unordered_set<T>` | `HashSet<T>` | `Set<T>` |
| `set<T>` | `TreeSet<T>` | `SortedSet<T>` |

## Idioms you'll use constantly
```java
map.getOrDefault(k, 0)
map.computeIfAbsent(k, x -> new ArrayList<>()).add(v);   // multimap pattern
map.merge(k, 1, Integer::sum);                            // frequency count

Deque<Integer> stack = new ArrayDeque<>();
stack.push(1); stack.pop(); stack.peek();
Deque<Integer> queue = new ArrayDeque<>();
queue.offer(1); queue.poll(); queue.peek();

PriorityQueue<Integer> minHeap = new PriorityQueue<>();
PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Comparator.reverseOrder());
```

## Sorting & comparators
```java
Collections.sort(list);                       // natural order (Comparable)
list.sort(Comparator.comparingInt(P::age).thenComparing(P::name).reversed());
Arrays.sort(arr);                             // primitives: dual-pivot quicksort
```

## ⚠️ Traps vs C++
- `PriorityQueue` is a **min-heap** (C++ default is max).
- Iterating + structurally modifying a collection → `ConcurrentModificationException` (use `Iterator.remove` or `removeIf`).
- `List.of(...)`, `Map.of(...)` are **immutable**.

## To add as you learn
- [ ] `Iterator` / `ListIterator` semantics
- [ ] `Collectors.groupingBy/toMap` (ties into streams, cheatsheet 06)
- [ ] Time complexities table for each structure
