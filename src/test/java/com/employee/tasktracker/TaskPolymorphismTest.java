package com.employee.tasktracker;

import com.employee.tasktracker.model.TaskItem;
import com.employee.tasktracker.model.WorkTask;
import com.employee.tasktracker.model.PersonalTask;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TaskPolymorphismTest {

    @Test
    void shouldReturnCorrectTaskTypes() {

        TaskItem workTask = new WorkTask(
                1,
                "Complete Report",
                "Prepare monthly report"
        );

        TaskItem personalTask = new PersonalTask(
                2,
                "Buy Groceries",
                "Purchase vegetables"
        );

        assertEquals("WORK", workTask.getTaskType());
        assertEquals("PERSONAL", personalTask.getTaskType());
    }

    @Test
    void shouldDisplayTaskSpecificDetails() {

        TaskItem workTask = new WorkTask(
                1,
                "Complete Report",
                "Prepare monthly report"
        );

        TaskItem personalTask = new PersonalTask(
                2,
                "Buy Groceries",
                "Purchase vegetables"
        );

        assertTrue(
                workTask.getDisplayDetails().contains("Complete Report")
        );

        assertTrue(
                personalTask.getDisplayDetails().contains("Buy Groceries")
        );
    }
}