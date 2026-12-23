package com.employee.tasktracker.model;

public abstract class TaskItem {

    private final int taskId;
    private final String title;
    private final String description;
    private boolean completed;

    protected TaskItem(int taskId, String title, String description) {

        if (taskId <= 0) {
            throw new IllegalArgumentException("Invalid task ID");
        }

        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Task title cannot be empty");
        }

        this.taskId = taskId;
        this.title = title.trim();
        this.description = description == null ? "" : description.trim();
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

    public abstract String getDisplayDetails();
}