package com.employee.tasktracker.model;

public class WorkTask extends TaskItem {

    public WorkTask(int taskId, String title, String description) {
        super(taskId, title, description);
    }

    @Override
    public String getTaskType() {
        return "WORK";
    }

    @Override
    public String getDisplayDetails() {
        return super.getDisplayDetails();
    }
}