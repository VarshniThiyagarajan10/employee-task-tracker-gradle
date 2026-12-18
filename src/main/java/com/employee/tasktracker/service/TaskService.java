package com.employee.tasktracker.service;

import com.employee.tasktracker.model.Task;
import com.employee.tasktracker.repository.TaskRepository;

import java.util.List;
import java.util.Optional;

public class TaskService {

    private final TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    public Task addTask(String title, String description) {

        if (title == null || title.trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Task title cannot be empty"
            );
        }

        String cleanedTitle = title.trim();

        if (cleanedTitle.length() > 255) {
            throw new IllegalArgumentException(
                    "Task title cannot exceed 255 characters"
            );
        }

        String cleanedDescription =
                description == null ? "" : description.trim();

        if (cleanedDescription.length() > 1000) {
            throw new IllegalArgumentException(
                    "Description cannot exceed 1000 characters"
            );
        }

        return repository.save(
                cleanedTitle,
                cleanedDescription
        );
    }

    public List<Task> getAllTasks() {
        return repository.findAll();
    }

    public Optional<Task> getTaskById(int taskId) {
        return repository.findById(taskId);
    }

    public boolean completeTask(int taskId) {

        if (taskId <= 0) {
            throw new IllegalArgumentException(
                    "Task ID must be positive"
            );
        }

        return repository.updateStatus(
                taskId,
                "COMPLETED"
        );
    }

    public boolean deleteTask(int taskId) {

        if (taskId <= 0) {
            throw new IllegalArgumentException(
                    "Task ID must be positive"
            );
        }

        return repository.deleteById(taskId);
    }
}