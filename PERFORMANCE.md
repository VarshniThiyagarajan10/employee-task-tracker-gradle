# Employee Task Tracker: Performance Analysis

## 1. Data Structures Used

### ArrayList<TaskItem>
- Maintains tasks in insertion order.
- Supports efficient task addition.
- Used to display all tasks.

### HashMap<Integer, TaskItem>
- Maps task IDs to task objects.
- Provides O(1) average-time lookup.
- Avoids repeatedly scanning the task list.

### HashSet<Integer>
- Tracks completed task IDs.
- Provides O(1) average-time membership checks.
- Prevents duplicate completed IDs.

## 2. Time Complexity

| Operation | Complexity | Explanation |
|---|---|---|
| Add task | O(1) average, amortized | ArrayList append and HashMap insertion |
| Find task by ID | O(1) average | HashMap lookup |
| Complete task | O(1) average | HashMap lookup and HashSet insertion |
| Check completion | O(1) average | HashSet membership lookup |
| Delete task | O(n) | ArrayList searches and shifts elements |
| View all tasks | O(n) | Copies the task list |

## 3. Performance Trade-offs

The application uses both ArrayList and HashMap.

ArrayList preserves insertion order, while HashMap provides fast
task retrieval by ID.

Deletion remains O(n) because removing an object from an
ArrayList requires searching for the object and shifting elements.

This is an acceptable trade-off for a small, single-user console application.

## 4. Performance-Sensitive Testing

TaskManagerTest includes a test that:

1. Creates 1,000 tasks.
2. Retrieves task ID 999.
3. Verifies that the correct task is returned.

The test validates lookup correctness with a larger dataset.

The O(1) average-time lookup claim is based on the use of
HashMap.get(), not on the test execution time.

## 5. Future Improvements

For larger applications, possible improvements include:

- Using LinkedHashMap to maintain insertion order with efficient ID-based deletion.
- Reducing duplicated storage where appropriate.
- Adding performance benchmarks using Java Microbenchmark Harness (JMH).
- Introducing thread-safe storage if concurrent access becomes necessary.

These changes are not required for the current single-user application.