
# Task Scheduler (Java)

## Overview

This is a simple console-based Task Scheduler built in Java.
It allows users to add, view, delete, save, and load tasks, as well as display them in a calendar format (daily, weekly, or monthly).

## Features

* Add new tasks with name, due date, and priority
* View all tasks sorted by due date
* Delete tasks by name
* Save and load tasks from a CSV file
* Display tasks in calendar view (day, week, month)

## Requirements

* Java 17 or later
* Works on Linux, macOS, or Windows (tested on Fedora)

## How to Run

1. Open a terminal and navigate to the project folder:

   ```bash
   cd ~/Music/TaskScheduler/src/main/java
   ```
2. Compile the code:

   ```bash
   javac scheduler/*.java
   ```
3. Run the program:

   ```bash
   java scheduler.Main
   ```

## File Structure

```
TaskScheduler/
 └── src/
      └── main/
           └── java/
                └── scheduler/
                     ├── Main.java
                     ├── Scheduler.java
                     └── Task.java
```

## Example Usage

```
=== TASK SCHEDULER ===
1. Add Task
2. View Tasks
3. Delete Task
4. Display Calendar
5. Save Tasks to File
6. Load Tasks from File
0. Exit
```

## Author

Ferrin Armstrong Mutuku
CSE 310 — Applied Programming
Task Scheduler with Integrated Calendar
