package com.employee.tasktracker.model;

public class PersonalTask extends TaskItem {

    public PersonalTask(int taskId, String title, String description) {
        super(taskId, title, description);
    }

    @Override
    public String getTaskType() {
        return "PERSONAL";
    }

    @Override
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