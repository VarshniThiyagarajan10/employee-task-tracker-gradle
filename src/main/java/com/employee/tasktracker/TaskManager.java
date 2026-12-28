package com.employee.tasktracker;

import com.employee.tasktracker.model.TaskItem;
import com.employee.tasktracker.exceptions.InvalidTaskException;
import com.employee.tasktracker.exceptions.TaskNotFoundException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class TaskManager {

    private final List<TaskItem> tasks = new ArrayList<>();

    private final Map<Integer, TaskItem> tasksById = new HashMap<>();

    private final Set<Integer> completedTaskIds = new HashSet<>();

    public void addTask(TaskItem task) {

        if (task == null) {
            throw new InvalidTaskException("Task cannot be null");
        }

        int taskId = task.getTaskId();

        if (tasksById.containsKey(taskId)) {
            throw new InvalidTaskException(
                    "Duplicate task ID: " + taskId
            );
        }

        tasks.add(task);
        tasksById.put(taskId, task);

        if (task.isCompleted()) {
            completedTaskIds.add(taskId);
        }
    }

    public TaskItem getTaskById(int taskId) {

        TaskItem task = tasksById.get(taskId);

        if (task == null) {
            throw new TaskNotFoundException(taskId);
        }

        return task;
    }

    public List<TaskItem> getAllTasks() {
        return List.copyOf(tasks);
    }

    public void completeTask(int taskId) {

        TaskItem task = getTaskById(taskId);

        task.markCompleted();
        completedTaskIds.add(taskId);
    }

    public void deleteTask(int taskId) {

        TaskItem task = getTaskById(taskId);

        tasks.remove(task);
        tasksById.remove(taskId);
        completedTaskIds.remove(taskId);
    }

    public boolean isTaskCompleted(int taskId) {
        return completedTaskIds.contains(taskId);
    }
}