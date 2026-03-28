# Design Notes

## Why `ArrayList` Instead of Array?
- Data size (students, courses, enrollments) changes during runtime.
- `ArrayList` grows dynamically, while arrays have fixed size.
- `ArrayList` provides convenient APIs (`add`, `remove`, `isEmpty`, `forEach`).

## Where Static Members Are Used and Why
- `util/idGenerator` uses static counters for student, course, and instructor IDs.
- Static counters ensure IDs increment globally across object instances.

## Where Inheritance Is Used and What We Gained
- `Student` and `Instructor` extend `Person`.
- Shared properties (`id`, `firstName`, `lastName`, `email`) and common behavior are centralized in one base class.
- This reduces duplicate code and keeps model classes easier to maintain.

## Separation of Concerns
- **Repository package**: domain/entity classes.
- **Service package**: business logic and menu actions.
- **Application entry**: starts the console app and handles top-level exceptions.

