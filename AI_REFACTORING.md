# AI-Assisted Refactoring Exercise

## 1. Objective

Improve the readability, maintainability, and efficiency of the
Employee Task Tracker using AI-assisted code review.

## 2. Code Selected for Refactoring

File: `Main.java`

Method: `handleAddTask()`

The existing implementation handles:
- Task type selection
- Input validation
- Task information collection
- Task creation
- Task storage
- Task ID generation
- User confirmation

## 3. Original Implementation

```java
private void handleAddTask() {

    displayTaskTypes();

    int taskType = readInteger("Choose task type: ");

    if (taskType != WORK_TASK && taskType != PERSONAL_TASK) {
        System.out.println("Invalid task type.");
        return;
    }

    String title = readText("Enter title: ");
    String description = readText("Enter description: ");

    TaskItem task = createTask(taskType, title, description);

    taskManager.addTask(task);
    nextTaskId++;

    System.out.println("Task created. ID: " + task.getTaskId());
}
```

## 4. AI Questions

### Question 1: How can this be made cleaner?

AI recommendations:

1. Separate task-type validation from input collection.
2. Extract task creation into a focused method.
3. Keep task ID generation consistent.
4. Avoid duplicated validation logic.
5. Preserve small methods and meaningful names.

### Question 2: What is the time complexity?

| Operation | Complexity |
|---|---|
| Validate task type | O(1) |
| Create task object | O(1), excluding string processing |
| Check duplicate ID | O(1) average |
| Add task to ArrayList | O(1) amortized |
| Add task to HashMap | O(1) average |

Overall task creation is O(1) average with bounded input sizes.

## 5. Manual Validation Plan

After refactoring:

- Run all JUnit tests.
- Verify WorkTask creation.
- Verify PersonalTask creation.
- Verify invalid task types are rejected.
- Verify task IDs remain unique.
- Verify the console menu still works.

## 6. Limitations

The original code is the existing application implementation,
not a mentor-provided messy-code sample.

The final refactored implementation and test results will be
documented after completing the refactoring.

## 7. Refactored Implementation

The original `handleAddTask()` method was simplified by extracting
task-type validation and task-saving responsibilities.

### Refactored Task Creation

```java
private void handleAddTask() {
    displayTaskTypes();

    int taskType = readInteger("Choose task type: ");

    if (!isValidTaskType(taskType)) {
        System.out.println("Invalid task type.");
        return;
    }

    String title = readText("Enter title: ");
    String description = readText("Enter description: ");

    TaskItem task = createTask(taskType, title, description);
    saveTask(task);
}
```

### Extracted Helper Methods

```java
private boolean isValidTaskType(int taskType) {
    return taskType == WORK_TASK || taskType == PERSONAL_TASK;
}

private void saveTask(TaskItem task) {
    taskManager.addTask(task);
    nextTaskId++;
    System.out.println("Task created. ID: " + task.getTaskId());
}
```

## 8. Manual Validation of AI Suggestions

The suggested refactoring was reviewed against the existing
business requirements.

Validation performed:

- Gradle clean build completed successfully.
- Existing JUnit tests passed.
- WorkTask creation tests passed.
- PersonalTask creation tests passed.
- Task completion tests passed.
- Task deletion tests passed.
- Invalid menu input tests passed.

The refactoring preserved existing behavior while reducing
the responsibilities of `handleAddTask()`.

## 9. Performance Impact

The refactoring does not change the algorithmic complexity.

Task creation remains O(1) average time with bounded input sizes.

The HashMap provides O(1) average-time duplicate ID checks
and task insertion.

## 10. Conclusion

AI-assisted refactoring improved separation of responsibilities,
readability, and maintainability without changing application behavior.

The original implementation was preserved in Git history,
and the refactored implementation was validated using JUnit tests.