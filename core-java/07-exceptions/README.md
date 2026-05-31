# core-java / 07-exceptions

**ROADMAP Module 7.** Cheatsheet: [`05-exceptions-and-resources.md`](../../cheatsheets/05-exceptions-and-resources.md)

## Example here
- `ExceptionsDemo.java` — checked vs unchecked, custom exception with a cause, multi-catch, try-with-resources (the RAII stand-in).

## Drill checklist
- [ ] Write an `AutoCloseable` and prove `close()` runs on exception
- [ ] Multi-catch two unrelated exceptions
- [ ] Wrap a low-level checked exception into a domain exception (preserve the cause)
- [ ] Show `finally` running even after a `return`
