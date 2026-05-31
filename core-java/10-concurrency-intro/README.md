# core-java / 10-concurrency-intro

**ROADMAP Module 10** (a teaser; deepened in Phase C). Cheatsheet: [`07-modern-features.md`](../../cheatsheets/07-modern-features.md)

## Example here
- `ThreadsDemo.java` — `Thread`/`Runnable`, `join`, a **virtual thread** (Java 21), and a race condition you can see.

## Drill checklist
- [ ] Fix the race with `synchronized`, then with `AtomicInteger`
- [ ] Submit tasks to an `ExecutorService` and collect `Future` results
- [ ] Spawn 10,000 virtual threads doing a simulated I/O sleep; observe how cheap they are
