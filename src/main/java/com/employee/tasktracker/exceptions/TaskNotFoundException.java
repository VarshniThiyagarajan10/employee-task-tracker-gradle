package com.employee.tasktracker.exceptions;

public class TaskNotFoundException extends RuntimeException {

    public TaskNotFoundException(int taskId) {
        super("Task not found with ID: " + taskId);
    }
}