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
        return super.getDisplayDetails();
    }
}