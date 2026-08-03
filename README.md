# To-Do List App (Java)

A console-based To-Do List application built in core Java. Demonstrates
object-oriented design, file-based persistence, and CRUD operations.

## Features
- Add a task (title + description)
- View all tasks
- Update a task's title/description
- Mark a task as completed
- Delete a task
- Tasks persist between runs (saved to `tasks.dat` using Java serialization)

## Project Structure
- `Task.java` — represents a single to-do item
- `TaskManager.java` — handles CRUD logic and file persistence
- `Main.java` — console menu / entry point

## How to Run

1. Make sure you have a JDK installed (Java 8+).
2. Open a terminal in this folder.
3. Compile:
   ```
   javac *.java
   ```
4. Run:
   ```
   java Main
   ```
5. Follow the on-screen menu to add, view, update, complete, or delete tasks.

Your tasks will be saved automatically to a `tasks.dat` file in the same
folder, so they'll still be there next time you run the app.

## Possible Next Steps (for your resume story)
- Add input validation (e.g. reject empty titles)
- Switch storage from serialization to a simple database (SQLite/MySQL) to
  practice JDBC
- Add due dates and priority levels
- Wrap it in a simple GUI using JavaFX or Swing
- Push it to GitHub with a proper README so you can link it on your resume
