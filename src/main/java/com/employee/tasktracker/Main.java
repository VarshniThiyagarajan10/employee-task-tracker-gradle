package com.employee.tasktracker;

import com.employee.tasktracker.exceptions.InvalidTaskException;
import com.employee.tasktracker.exceptions.TaskNotFoundException;
import com.employee.tasktracker.model.PersonalTask;
import com.employee.tasktracker.model.TaskItem;
import com.employee.tasktracker.model.WorkTask;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {

    private static final int ADD_TASK = 1;
    private static final int VIEW_TASKS = 2;
    private static final int COMPLETE_TASK = 3;
    private static final int DELETE_TASK = 4;
    private static final int EXIT = 5;

    private static final int WORK_TASK = 1;
    private static final int PERSONAL_TASK = 2;

    private final Scanner scanner;
    private final TaskManager taskManager;

    private int nextTaskId = 1;

    public Main(Scanner scanner, TaskManager taskManager) {
        this.scanner = scanner;
        this.taskManager = taskManager;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        TaskManager manager = new TaskManager();

        Main application = new Main(scanner, manager);
        application.start();
    }

    public void start() {

        try {
            while (true) {
                displayMenu();

                int choice = readInteger("Choose an option: ");

                if (choice == EXIT) {
                    System.out.println("Exiting application.");
                    return;
                }

                executeCommand(choice);
            }
        } catch (NoSuchElementException exception) {
            System.out.println("\nInput closed. Exiting application.");
        }
    }

    private void executeCommand(int choice) {

        try {
            switch (choice) {
                case ADD_TASK -> handleAddTask();
                case VIEW_TASKS -> handleViewTasks();
                case COMPLETE_TASK -> handleCompleteTask();
                case DELETE_TASK -> handleDeleteTask();
                default -> System.out.println("Invalid menu option.");
            }
        } catch (InvalidTaskException | TaskNotFoundException exception) {
            System.out.println("Error: " + exception.getMessage());
        }
    }

    private void displayMenu() {

        System.out.println("\n===== Employee Task Tracker =====");
        System.out.println("1. Add Task");
        System.out.println("2. View Tasks");
        System.out.println("3. Mark Task as Completed");
        System.out.println("4. Delete Task");
        System.out.println("5. Exit");
    }

    private void handleAddTask() {

        displayTaskTypes();

        int taskType = readInteger("Choose task type: ");

        if (!isValidTaskType(taskType)) {
            System.out.println("Invalid task type.");
            return;
        }

        String title = readText("Enter title: ");
        String description = readText("Enter description: ");

        TaskItem task = createTask(taskType, title, description);

        saveTask(task);
    }

    private boolean isValidTaskType(int taskType) {
        return taskType == WORK_TASK || taskType == PERSONAL_TASK;
    }

    private void saveTask(TaskItem task) {

        taskManager.addTask(task);
        nextTaskId++;

        System.out.println("Task created. ID: " + task.getTaskId());
    }

    private void displayTaskTypes() {

        System.out.println("\n===== Task Types =====");
        System.out.println("1. Work Task");
        System.out.println("2. Personal Task");
    }

    private TaskItem createTask(int type, String title, String description) {

        if (nextTaskId <= 0) {
            throw new InvalidTaskException("Task ID limit reached.");
        }

        return switch (type) {
            case WORK_TASK -> new WorkTask(nextTaskId, title, description);
            case PERSONAL_TASK -> new PersonalTask(nextTaskId, title, description);
            default -> throw new InvalidTaskException("Invalid task type.");
        };
    }

    private void handleViewTasks() {

        List<TaskItem> tasks = taskManager.getAllTasks();

        if (tasks.isEmpty()) {
            System.out.println("No tasks available.");
            return;
        }

        System.out.println("\n===== All Tasks =====");

        for (TaskItem task : tasks) {
            System.out.println(task.getDisplayDetails());
        }
    }

    private void handleCompleteTask() {

        int taskId = readInteger("Enter task ID: ");

        TaskItem task = taskManager.getTaskById(taskId);

        if (task.isCompleted()) {
            System.out.println("Task is already completed.");
            return;
        }

        taskManager.completeTask(taskId);

        System.out.println("Task completed successfully.");
    }

    private void handleDeleteTask() {

        int taskId = readInteger("Enter task ID: ");

        taskManager.deleteTask(taskId);

        System.out.println("Task deleted successfully.");
    }

    private String readText(String message) {

        System.out.print(message);
        return scanner.nextLine();
    }

    private int readInteger(String message) {

        while (true) {
            String input = readText(message);

            try {
                return Integer.parseInt(input.trim());
            } catch (NumberFormatException exception) {
                System.out.println("Invalid input. Enter a valid number.");
            }
        }
    }
}