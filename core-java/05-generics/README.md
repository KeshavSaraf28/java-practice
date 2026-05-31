# core-java / 05-generics

**ROADMAP Module 5.** Cheatsheet: [`03-generics-vs-templates.md`](../../cheatsheets/03-generics-vs-templates.md)

> This is where the **DSA track** begins (see `dsa/`).

## Example here
- `GenericsDemo.java` — generic class `Box<T>`, bounded generic method, wildcard (`? extends`), erasure notes.

## Drill checklist
- [ ] A generic `Pair<A,B>` (or use a `record`)
- [ ] A `<T extends Comparable<T>>` method (e.g. `min`, sort a list)
- [ ] Demonstrate why `new T[n]` fails and the `Object[]`+cast workaround
- [ ] A `? super T` consumer example (PECS)
