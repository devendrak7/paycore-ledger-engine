# PayCore — Mini UPI & Digital Wallet Ledger Engine

A modular backend ledger engine designed to enforce financial data integrity, immutability, idempotency, and fraud validation.

## Project Evolution Roadmap
- [ ] **V1 (In Progress):** Pure Core Java LLD — `long` paise precision, Immutable Receipts, Defensive Copying, Dynamic Array Ledger, File I/O.
- [ ] **V2 (Planned):** Collections Framework, Java 8 Streams Analytics, Custom Exceptions.
- [ ] **V3 (Planned):** Multithreading & Concurrency — Deadlock-free account locking, preventing double-spending.
- [ ] **V4 (Planned):** Spring Boot REST APIs, PostgreSQL + JPA, Spring Security (JWT), Docker.

## V1 Architecture (`com.paycore`)
- `enums/` — Payment modes (with basis-point fee math) & transaction statuses
- `rules/` — Read-only views, marker interfaces, fraud rules, ledger & processor contracts
- `model/` — Immutable receipts (Builder pattern), dynamic receipt log, account hierarchy
- `service/` — Account registry, transaction orchestration, platform fee accounting
- `io/` & `app/` — Batch file processor & interactive CLI

## How to Compile & Run (V1)
```bash
javac -d out src/com/paycore/*/*.java
java -cp out com.paycore.app.Main
