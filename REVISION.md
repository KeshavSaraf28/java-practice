# Revision — spaced repetition that makes it stick

Syntax fades fast if you only see it once. This system uses **active recall** (reproduce it from
memory, don't just re-read) on an **expanding schedule** so each topic gets cheaper to maintain
over time. Tracked in [`progress-tracker.csv`](progress-tracker.csv).

## The intervals (Leitner stages)

| Stage | Review after | Meaning |
|------:|:-------------|:--------|
| 0 | — | Just learned today (`FirstDone`) |
| 1 | **1 day** | next day |
| 2 | **3 days** | |
| 3 | **1 week** | |
| 4 | **2 weeks** | |
| 5 | **1 month** | |
| 6 | **2 months** → "burned in" | revisit only if it feels rusty |

**Rule:** when a topic is due, recall it (see methods below).
- Recalled cleanly → **advance one stage**, set `NextReview` accordingly, bump `Confidence`.
- Struggled → **reset to stage 1** (review again tomorrow). That reset is the whole point.

## How to revise a topic (active recall, ~5–15 min each)

1. **Re-derive from the cheatsheet, blank page first.** Cover the relevant `cheatsheets/*.md` and
   write the syntax/idiom from memory, *then* check. Update the cheatsheet with anything you missed.
2. **Re-run a drill.** Open the matching `core-java/NN-*/` file, delete the body, retype it.
3. **DSA: re-implement blind.** Recreate a data structure or re-solve a problem from scratch with
   its JUnit test green — no peeking. This is the highest-value rep.

## The tracker (`progress-tracker.csv`)

Columns: `Topic, Phase, Module, Status, FirstDone, ReviewStage, NextReview, Confidence, Notes`
- `Status`: `todo` → `learning` → `done` (done = first pass complete; reviews continue)
- `FirstDone`: date you finished the first pass (ISO `YYYY-MM-DD`)
- `ReviewStage`: 0–6 from the table above
- `NextReview`: when it's next due (sort by this column to see today's queue)
- `Confidence`: 1–5, your honest recall quality at the last review
- `Notes`: gotchas, the C++ contrast that tripped you, links

> Tip: open the CSV in any spreadsheet, sort by `NextReview` ascending — everything on/before today
> is your queue.

## Weekly ritual — "Friday review" (~60–90 min)

- **~70% new material** (push forward through the ROADMAP), **~30% reviews** (clear the due queue).
- Then a fixed warm-down: **re-implement one data structure blind** + **re-solve two due problems**
  from `dsa/`. If either is shaky, reset those rows to stage 1.
- Spend 5 minutes updating cheatsheets with this week's "I keep forgetting this" items.

## Worked example

You finish *Module 6 — Collections* on 2026-06-20:
```
Collections vs STL,A,6,done,2026-06-20,1,2026-06-21,3,"ArrayDeque for stack+queue; computeIfAbsent"
```
- 06-21 review goes well → stage 2, `NextReview` = 2026-06-24.
- 06-24 you blank on `computeIfAbsent` → reset to stage 1, `NextReview` = 2026-06-25, note it.

Consistency beats intensity: a short daily pass over the due queue is worth more than a marathon.
