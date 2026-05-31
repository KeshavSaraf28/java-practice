# dsa — data structures, algorithms & problems (Maven + JUnit 5)

A real Maven project. For each topic: **implement from scratch** *and* **solve problems**, each
backed by a JUnit test. This is where the DSA track (ROADMAP Phase A, from Module 5) lives.

## Run the tests (with Java 21)

From this `dsa/` folder, pin Java 21 explicitly (the system default is Java 8):
```bash
JAVA_HOME="$HOME/.sdkman/candidates/java/21.0.11-tem" mvn test
```
Or activate the repo JDK for your shell first, then use plain `mvn`:
```bash
sdk env       # from the repo root; run `hash -r` if you used java/mvn earlier in this shell
mvn test
```

## Layout
```
src/main/java/dsa/
  datastructures/   from-scratch structures   (DynamicArray seeded)
  algorithms/       algorithms                 (Sorting seeded)
  problems/         pattern-grouped problems   (twopointers/TwoSumSorted seeded)
src/test/java/dsa/  mirrored JUnit 5 tests
```

## Workflow per topic
1. Implement under `src/main/java/dsa/...`.
2. Add a test at the **mirrored** path under `src/test/java/dsa/...`.
3. `mvn test` until green, then log it in [`../progress-tracker.csv`](../progress-tracker.csv).

Checklists live in each subfolder's README and in [`../ROADMAP.md`](../ROADMAP.md) (DSA track).
