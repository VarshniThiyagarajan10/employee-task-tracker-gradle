package com.employee.tasktracker.model;

import com.employee.tasktracker.exceptions.InvalidTaskException;

public abstract class TaskItem {

    private final int taskId;
    private final String title;
    private final String description;
    private boolean completed;

    protected TaskItem(int taskId, String title, String description) {

        if (taskId <= 0) {
            throw new InvalidTaskException("Task ID must be positive");
        }

        if (title == null || title.isBlank()) {
            throw new InvalidTaskException("Task title cannot be empty");
        }

        this.taskId = taskId;
        this.title = title.trim();
        this.description = description == null
                ? ""
                : description.trim();

        this.completed = false;
    }

    public int getTaskId() {
        return taskId;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void markCompleted() {
        completed = true;
    }

    public abstract String getTaskType();

    public String getDisplayDetails() {
        return String.format(
                "Type: %s | ID: %d | Title: %s | Status: %s",
                getTaskType(),
                getTaskId(),
                getTitle(),
                isCompleted() ? "COMPLETED" : "PENDING"
        );
    }
}