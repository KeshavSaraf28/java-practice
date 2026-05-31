# Java Practice — a C++ developer's path to modern Java + DSA

A structured, self-paced workspace for learning **modern Java (21 LTS)** when you already
know **C++ well**. The focus is *syntax and idioms* (you know the concepts) plus **DSA
practice in Java**, with a built-in **spaced-repetition revision** system.

> **You already know:** OOP, memory model, pointers/refs, templates, STL, recursion, DSA.
> **This repo teaches:** how all of that is *spelled and idiomatically done* in Java, plus the
> features Java has that C++ doesn't lean on the same way (GC, checked exceptions, the
> Collections Framework, streams/lambdas, records, sealed types, pattern matching).

---

## 0. Java versions on this machine

| Where | Java | Why |
|---|---|---|
| **Everywhere (system default)** | **8** (`/usr/lib/jvm/java-8-openjdk-amd64`) | Left untouched for your other work |
| **This repo only** | **21 LTS** (Temurin `21.0.11-tem`, via SDKMAN) | Modern Java for learning |

Java is managed by [SDKMAN](https://sdkman.io/). The global default is Java 8; this folder is
pinned to Java 21 by [`.sdkmanrc`](.sdkmanrc). Switching is **shell-local** — it never changes
your system default.

### How to run things

**Plain syntax-drill files** (in `core-java/`) — use the helper, which auto-selects Java 21:
```bash
./tools/run.sh core-java/01-basics/Fibonacci.java
```
Or activate Java 21 for your current shell, then use Java's single-file launch directly:
```bash
sdk env                                   # run from the repo root; switches THIS shell to 21
java core-java/01-basics/Fibonacci.java   # Java 11+ can run a single .java file with no compile step
```
> Tip: if `java` was already used in the same shell before `sdk env`, run `hash -r` once.

**DSA module** (in `dsa/`) — a real Maven project with JUnit tests:
```bash
cd dsa
JAVA_HOME="$HOME/.sdkman/candidates/java/21.0.11-tem" mvn test
```
(Maven needs `JAVA_HOME` pointed at 21 explicitly, since the system default is 8.)

---

## 1. Repository layout

```
java_practice/
├── README.md            <- you are here
├── ROADMAP.md           <- the full curriculum: Phase A (fluency+DSA) -> B (backend) -> C (depth)
├── REVISION.md          <- the spaced-repetition system + weekly ritual
├── progress-tracker.csv <- one row per topic: status, confidence, next review date
├── .sdkmanrc            <- pins this repo to Java 21
│
├── cheatsheets/         <- C++ -> Java quick references (your revision anchors)
├── core-java/           <- plain runnable files for fast syntax drills (10 topic folders)
├── dsa/                 <- Maven module: data structures + algorithms + problems, all JUnit-tested
└── tools/
    ├── run.sh           <- run a core-java file on Java 21 without changing your default
    └── progress-ui/     <- local web UI for tracking progress (replaces editing CSV by hand)
        ├── server.py    <- Python HTTP server (no external deps); run with `python3 server.py`
        └── index.html   <- single-page app; opens at http://localhost:8765
```

### Progress UI

A local web UI that reads/writes `ROADMAP.md` and `progress-tracker.csv` so you never touch those files directly:

```bash
python3 tools/progress-ui/server.py
# then open http://localhost:8765
```

Features: tick ROADMAP checklist items, update status/stage/notes per topic, see what's due for review today, and quickly log "recalled cleanly" or "struggled" after a review session.

Each folder has its own `README.md` with a **topic checklist** and one **worked example** to
copy the pattern from. You grow the rest as you learn.

---

## 2. How to use this repo

1. **Read [`ROADMAP.md`](ROADMAP.md)** — it lists every topic in order, each framed as
   "here's the C++ thing → here's the Java way." Work top to bottom.
2. **For each topic:** read the relevant `cheatsheets/*.md`, then write drills in the matching
   `core-java/NN-*/` folder until the syntax is automatic.
3. **From generics onward, do DSA in parallel** in `dsa/` — implement the structure from
   scratch *and* solve a few pattern problems, each with a JUnit test.
4. **Log it** in `progress-tracker.csv` and follow **[`REVISION.md`](REVISION.md)** so topics
   actually stick (spaced repetition: 1d → 3d → 1w → 2w → 1m → 2m).
5. **Tick the checkboxes** in each folder/ROADMAP as you go.

---

## 3. Conventions

- `core-java/` files: **no `package` declaration**, one `class` per file with a `main`, so
  `java File.java` just works. Keep them small and experiment freely.
- `dsa/` files: proper packages (`dsa.datastructures`, `dsa.algorithms`, `dsa.problems.*`) and a
  mirrored test under `src/test/java/`. Every solution gets at least one JUnit test.
- Comments should call out the **C++ contrast** where it's instructive (e.g. "no `delete`; GC
  handles this", "`equals` not `==`", "generics are erased, unlike templates").

Happy hacking. Start at [`ROADMAP.md`](ROADMAP.md).
