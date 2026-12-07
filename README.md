# A2-XiaohanWu

**PROG2004 Object Oriented Programming — Assessment 2**

Theme Park Attraction and Visitor Management System

- **Author:** Xiaohan Wu
- **Student ID:** 25259447

---

## 1. Overview

This project is the backbone of a theme park attraction and visitor management
system for a single day of operation. It models the park's people (staff and
visitors), its attractions (rides and shows), the facilities that need safety
inspections (rides and toilets), the waiting lines and visit histories, the
whole park as a collection, persistent storage, and concurrent operation.

There is no user interface. `AssignmentTwo` contains a scripted simulation
whose console output is the window into the running system.

The implementation only uses concepts covered in Modules 1–6: encapsulation,
inheritance, polymorphism, abstract classes, interfaces, `toString`,
`equals`/`hashCode`, Java collections, file I/O with `try-with-resources`, and
concurrency with `Runnable`, `ExecutorService` and `synchronized`.

---

## 2. Compile and run

From the project root:

```bash
javac -encoding UTF-8 -d out src/*.java
java -cp out AssignmentTwo
```

On Windows PowerShell:

```powershell
javac -encoding UTF-8 -d out src\*.java
java -cp out AssignmentTwo
```

The program prints eight labelled sections, one for each part of the brief.
Part 7 creates `park-data.txt` and `corrupted-park.txt` in the working
directory; both are ignored by Git.

---

## 3. Source files

| File | Responsibility |
|---|---|
| `Person.java` | Abstract base for everyone in the park; validated numeric ID, name, age; identity by ID. |
| `Staff.java` | Staff member with a role; default-role constructor; inspects any `Inspectable`. |
| `Visitor.java` | Visitor with a ticket type; natural ordering by age via `Comparable`. |
| `Inspectable.java` | Small contract for anything staff can inspect. |
| `Attraction.java` | Abstract shared machinery: waiting queue, visit history, operator, cycle counter, template `runCycle`. |
| `Ride.java` | Ride that implements `Inspectable`; runs only when open and someone is waiting. |
| `Show.java` | Show that runs even to an empty house. |
| `Toilet.java` | Facility that is not an attraction but is inspectable. |
| `VisitorNameComparator.java` | Independent order by name, then ticket type, then ID. |
| `ThemePark.java` | `HashMap` of attractions, park-wide report and distinct visitor statistics. |
| `ParkBackup.java` | Saves and restores the whole park in a single delimited text file. |
| `AttractionTask.java` | `Runnable` that runs cycles for one attraction on a worker thread. |
| `AssignmentTwo.java` | Entry point; demonstrates Parts 1–8 with segmented comments. |

---

## 4. Design decisions

### 4.1 The four pillars

- **Encapsulation** — every field is `private final` (or private where it
  changes); validation happens in constructors; collections are exposed as
  copies through `getWaitingLineSnapshot()` and `getVisitHistorySnapshot()`.
- **Inheritance** — `Staff` extends `Person`; `Ride` and `Show` extend
  `Attraction`, so the queue, history, operator and cycle counter are written
  once.
- **Polymorphism** — `Attraction.runCycle()` calls the overridden
  `canRunCycle()`, so a ride refuses an empty line while a show performs;
  `Staff.performInspection(Inspectable)` inspects a ride or a toilet without
  knowing which one it received.
- **Abstraction** — `Attraction` is abstract because a generic attraction is
  meaningless; `Inspectable` exposes only inspection behaviour, which lets
  `Toilet` share a contract with `Ride` despite having no common ancestor.

### 4.2 Collections

| Collection | Where | Why |
|---|---|---|
| `Queue<Visitor>` backed by `ArrayDeque` | `Attraction.waitingLine` | FIFO service with constant-time `offer`/`poll`; an `ArrayList` would shift elements on removal, and a stack would reverse arrival order. |
| `ArrayList<Visitor>` | `Attraction.visitHistory` | Ordered log that grows freely, supports iteration and indexed sorting, and allows repeat visits; a `HashSet` would wrongly remove duplicates. |
| `HashMap<String, Attraction>` | `ThemePark.attractions` | Direct lookup by attraction ID instead of a linear search. |
| `HashSet<Visitor>` | `ThemePark.getDistinctVisitorCount()` | Counts each person once; relies on `Person.equals`/`hashCode` by ID. |
| `Comparable<Visitor>` | `Visitor.compareTo` | Natural order by age, with ID as tie-breaker. |
| `Comparator<Visitor>` | `VisitorNameComparator` | A second, independent order by name and ticket type; a class can have only one natural order. |

### 4.3 Persistence

`ParkBackup` writes one line per record, with fields separated by `|`
(commas may appear in names):

```
ATTRACTION|Ride|R01|Thunder Coaster|2|3
OPERATOR|R01|1001|Alice Johnson|34|Ride Operator
WAITING|R01|2001|John Carter|25|Adult
HISTORY|R01|2002|Mary Lee|30|Child
```

`BufferedReader`/`BufferedWriter` avoid per-character disk access, and
`try-with-resources` guarantees the streams close. A missing file produces an
empty park; a malformed line is reported and skipped so the remaining data
still loads.

### 4.4 Concurrency

`AttractionTask` implements `Runnable` and is submitted to a fixed-size
`ExecutorService`. Each cycle's served count is added through
`ThemePark.addServedCount`, which is `synchronized`, so concurrent updates are
never lost. The main thread waits for `isTerminated()` and then compares the
park-wide total with the sum of both histories.

---

## 5. Demonstration

`AssignmentTwo.main` is segmented into eight commented parts:

1. People: creation, printing, age ordering, ID equality, invalid input.
2. Attractions: operator assignment/removal, inspecting a ride and a toilet.
3. Waiting line: FIFO join, display, removal, empty-line handling.
4. Visit history: recording, membership check, ordering by age and by name.
5. Operating: normal cycles, empty line, missing operator, closed for inspection, empty-house show.
6. Park management: registration, lookup, per-attraction and distinct visitor counts.
7. Backup: save, restore, missing file, corrupted line.
8. Concurrency: ride and show in a thread pool, shared total reconciliation.

---

## 6. Demonstration video

The five-minute walkthrough is available here:

> **Video link:** _(to be added after recording)_

---

## 7. Generated documentation

The `javadoc/` directory contains the generated API documentation. Open
`javadoc/index.html` in a browser.
