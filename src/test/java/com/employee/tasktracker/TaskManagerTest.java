package com.employee.tasktracker;

import com.employee.tasktracker.model.TaskItem;
import com.employee.tasktracker.model.WorkTask;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TaskManagerTest {

    @Test
    void shouldAddAndRetrieveTaskById() {

        TaskManager manager = new TaskManager();

        TaskItem task = new WorkTask(
                1,
                "Complete Report",
                "Prepare monthly report"
        );

        manager.addTask(task);

        TaskItem retrievedTask = manager.getTaskById(1);

        assertSame(task, retrievedTask);
    }
    @Test
    void shouldMarkTaskAsCompleted() {

        TaskManager manager = new TaskManager();
        TaskItem task = new WorkTask(1, "Complete Report", "");

        manager.addTask(task);
        manager.completeTask(1);

        assertTrue(manager.isTaskCompleted(1));
        assertTrue(manager.getTaskById(1).isCompleted());
    }

    @Test
    void shouldDeleteCorrectTask() {

        TaskManager manager = new TaskManager();

        manager.addTask(new WorkTask(1, "Task One", ""));
        manager.addTask(new WorkTask(2, "Task Two", ""));

        manager.deleteTask(1);

        assertThrows(
                com.employee.tasktracker.exceptions.TaskNotFoundException.class,
                () -> manager.getTaskById(1)
        );

        assertEquals("Task Two", manager.getTaskById(2).getTitle());
        assertEquals(1, manager.getAllTasks().size());
    }

    @Test
    void shouldRemoveCompletedIdAfterDeletion() {

        TaskManager manager = new TaskManager();

        manager.addTask(new WorkTask(1, "Complete Report", ""));
        manager.completeTask(1);
        manager.deleteTask(1);

        assertFalse(manager.isTaskCompleted(1));
    }
    @Test
    void shouldNotOverwriteExistingTaskWhenDuplicateIdIsAdded() {

        TaskManager manager = new TaskManager();

        TaskItem originalTask =
                new WorkTask(1, "Original Task", "");

        TaskItem duplicateTask =
                new WorkTask(1, "Duplicate Task", "");

        manager.addTask(originalTask);

        assertThrows(
                com.employee.tasktracker.exceptions.InvalidTaskException.class,
                () -> manager.addTask(duplicateTask)
        );

        assertSame(originalTask, manager.getTaskById(1));
        assertEquals(1, manager.getAllTasks().size());
    }
    @Test
    void shouldUseMapForTaskLookup() {

        TaskManager manager = new TaskManager();

        for (int id = 1; id <= 1000; id++) {
            manager.addTask(
                    new WorkTask(id, "Task " + id, "")
            );
        }

        TaskItem retrievedTask = manager.getTaskById(999);

        assertEquals(999, retrievedTask.getTaskId());
        assertEquals("Task 999", retrievedTask.getTitle());
    }
}