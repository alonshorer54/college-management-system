# College Management System

A console-based college management system written in **Java**, built as the capstone assignment for the
Object-Oriented Design course (Afeka Tel Aviv Academic College of Engineering).

The system manages the organisational and academic structure of a college — lecturers, departments and
academic committees — while enforcing real domain rules such as degree-based eligibility for committee
chairmanship. All data is persisted automatically between runs.

## Design patterns

The project was developed in three iterations, each one refactoring the previous design:

| Pattern | Class | Problem it solves |
|---|---|---|
| **Facade** | `CollegeFacade` | The UI had to know several subsystem classes (`College`, `LecturerFactory`, `DataManager`) and orchestrate multi-step flows itself. The facade exposes one entry point per use case and hides the subsystem. |
| **Factory Method** | `LecturerFactory` | The UI built the concrete `Lecturer` subclass itself with a switch, so it was coupled to the whole hierarchy. Creation now lives in one place, and adding a new degree type means changing only the factory. |
| **Singleton** | `DataManager` | Several parts of the program could create separate instances reading and writing the same file. Now a single instance, reached through `getInstance()`, is the one point of control over persistence. |

## Object-oriented design

- **Inheritance hierarchy** — `Lecturer` as the abstract base, specialised by `RegularLecturer`, `Doctor`
  and `Professor`, each with its own salary calculation and publication rules.
- **Interface** — `Publishable` marks the academic ranks that are allowed to publish articles, so the
  "can publish" capability is decoupled from the class hierarchy.
- **Enum** — `DegreeLvl` (`BACHELOR`, `MASTER`, `PHD`, `PROFESSOR`) drives the eligibility rules.
- **Comparators** — `LecturerNameComparator` and `LecturerSalaryComparator` implement `Comparator<Lecturer>`,
  so the sort criterion is chosen by the caller at runtime instead of being hard-coded into the model.
- **Collections & iterators** — the domain model was refactored from `List` to `Set` (`HashSet`) to make
  duplicate entries structurally impossible, with matching `equals` / `hashCode` implementations on every
  entity. All traversal goes through explicit `Iterator`s.
- **Separation of concerns** — `CollegeUI` handles interaction, `CollegeFacade` handles orchestration,
  `College` holds the domain model, and `DataManager` handles persistence.

## Persistence

State is saved to `data.ser` via Java **serialization**. On startup the system loads the file if it
exists, otherwise it prompts for a new college name. Saving is wired to a **shutdown hook**, so data is
written even if the process exits unexpectedly.

## Features

- Add lecturers with academic rank, salary and article tracking
- Create departments and assign lecturers to them
- Create academic committees and appoint an eligible chairperson (PhD or Professor only)
- Add and remove committee members
- Replace an existing committee chairperson
- Salary reports — college-wide average and per-department average
- Compare article counts between doctors and professors
- Compare committees by member count or by total articles published
- Duplicate an existing committee into a new one
- Print lecturers sorted by a user-selected criterion

## Running it

Requires **JDK 17** or newer.

```bash
javac -d out src/College_Project/*.java
```

```bash
java -cp out College_Project.Main
```

The system starts an interactive menu. Choosing `0` (Exit) saves all data back to `data.ser`.

## Project structure

```
src/College_Project/
├── Main.java                      # entry point
├── CollegeUI.java                 # interactive console menu
├── CollegeFacade.java             # Facade — one method per use case
├── College.java                   # aggregate root of the domain model
├── DataManager.java               # serialization / deserialization
├── LecturerFactory.java           # Factory for the Lecturer hierarchy
├── Lecturer.java                  # abstract base
├── RegularLecturer.java
├── Doctor.java
├── Professor.java
├── Publishable.java               # capability interface
├── DegreeLvl.java                 # enum of academic ranks
├── Department.java
├── Committee.java
├── LecturerNameComparator.java
└── LecturerSalaryComparator.java
```

## Context

Course: Object-Oriented Design (10119), B.Sc. Software Engineering, Afeka Tel Aviv Academic College of
Engineering.
