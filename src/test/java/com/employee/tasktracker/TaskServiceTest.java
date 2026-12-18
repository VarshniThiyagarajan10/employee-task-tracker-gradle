package com.employee.tasktracker;

import com.employee.tasktracker.model.Task;
import com.employee.tasktracker.repository.TaskRepository;
import com.employee.tasktracker.service.TaskService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class TaskServiceTest {

    private TaskService service;

    @BeforeEach
    void setUp() {

        String databaseUrl =
                "jdbc:h2:mem:test_" +
                        UUID.randomUUID().toString().replace("-", "") +
                        ";DB_CLOSE_DELAY=-1";

        TaskRepository repository =
                new TaskRepository(databaseUrl);

        service = new TaskService(repository);
    }

    @Test
    void shouldAddTaskSuccessfully() {

        Task task = service.addTask(
                "Complete Assignment",
                "Implement H2 database"
        );

        assertNotNull(task);
        assertTrue(task.getTaskId() > 0);
        assertEquals("PENDING", task.getStatus());
    }

    @Test
    void shouldRejectEmptyTaskTitle() {

        assertThrows(
                IllegalArgumentException.class,
                () -> service.addTask("   ", "Description")
        );
    }

    @Test
    void shouldRetrieveAllTasks() {

        service.addTask("Task 1", "Description 1");
        service.addTask("Task 2", "Description 2");

        assertEquals(2, service.getAllTasks().size());
    }

    @Test
    void shouldFindTaskById() {

        Task task = service.addTask(
                "Testing",
                "JUnit testing"
        );

        assertTrue(
                service.getTaskById(task.getTaskId()).isPresent()
        );
    }

    @Test
    void shouldCompleteTask() {

        Task task = service.addTask(
                "Complete Project",
                "Java assignment"
        );

        boolean completed =
                service.completeTask(task.getTaskId());

        assertTrue(completed);

        Task updatedTask = service
                .getTaskById(task.getTaskId())
                .orElseThrow();

        assertEquals("COMPLETED", updatedTask.getStatus());
    }

    @Test
    void shouldNotCompleteTaskTwice() {

        Task task = service.addTask(
                "Testing",
                "Complete task twice"
        );

        assertTrue(
                service.completeTask(task.getTaskId())
        );

        assertFalse(
                service.completeTask(task.getTaskId())
        );
    }

    @Test
    void shouldDeleteTask() {

        Task task = service.addTask(
                "Delete Task",
                "Testing deletion"
        );

        boolean deleted =
                service.deleteTask(task.getTaskId());

        assertTrue(deleted);

        assertTrue(
                service.getTaskById(task.getTaskId()).isEmpty()
        );
    }

    @Test
    void shouldReturnFalseForNonexistentTask() {

        assertFalse(service.deleteTask(999));

        assertFalse(service.completeTask(999));
    }
}