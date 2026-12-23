package com.employee.tasktracker;

import com.employee.tasktracker.exceptions.InvalidTaskException;
import com.employee.tasktracker.exceptions.TaskNotFoundException;
import com.employee.tasktracker.model.WorkTask;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TaskExceptionTest {

    @Test
    void shouldRejectNullTask() {
        TaskManager manager = new TaskManager();

        assertThrows(
                InvalidTaskException.class,
                () -> manager.addTask(null)
        );
    }

    @Test
    void shouldRejectDuplicateTaskId() {
        TaskManager manager = new TaskManager();

        manager.addTask(new WorkTask(1, "Task One", ""));

        assertThrows(
                InvalidTaskException.class,
                () -> manager.addTask(
                        new WorkTask(1, "Task Two", "")
                )
        );
    }

    @Test
    void shouldThrowWhenTaskNotFound() {
        TaskManager manager = new TaskManager();

        assertThrows(
                TaskNotFoundException.class,
                () -> manager.getTaskById(999)
        );
    }
}