# Employee Task Tracker

## Project Description
A Java console application for managing employee tasks using
Gradle, JDBC, and an H2 in-memory database.

## Technologies Used
- Java 17
- Gradle
- H2 Database
- JDBC
- JUnit 5

## Features
- Add a task
- View all tasks
- Mark a task as completed
- Delete a task
- Automatic task ID generation
- Input validation

## Project Architecture
- Model: Represents task data
- Repository: Performs database CRUD operations
- Service: Handles business logic and validation
- Main: Provides the console interface

## How to Run

### Prerequisites
Java 17 and an internet connection for the initial Gradle dependency download.

### Build
```powershell
.\gradlew.bat clean build
```

### Run
```powershell
.\gradlew.bat run --console=plain
```

### Run JUnit Tests
```powershell
.\gradlew.bat test
```

## Sample Input and Output

```text
===== Employee Task Tracker =====
1. Add Task
2. View Tasks
3. Mark Task as Completed
4. Delete Task
5. Exit

Choose an option: 1
Enter title: Complete Java Assignment
Enter description: Implement H2 database
Task created. ID: 1

Choose an option: 2
Task ID: 1
Title: Complete Java Assignment
Description: Implement H2 database
Status: PENDING

Choose an option: 3
Enter task ID: 1
Task completed successfully.

Choose an option: 4
Enter task ID: 1
Task deleted successfully.

Choose an option: 5
Exiting application.
```

## Assumptions and Limitations
- Tasks are stored in an H2 in-memory database.
- Data is lost when the application terminates.
- New tasks initially have PENDING status.
- Task descriptions are optional.
- The application is designed for a single console user.
- Authentication and persistent storage are not implemented.