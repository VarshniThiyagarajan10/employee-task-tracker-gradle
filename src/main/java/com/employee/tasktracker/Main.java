package com.employee.tasktracker;

import com.employee.tasktracker.model.Task;
import com.employee.tasktracker.repository.TaskRepository;
import com.employee.tasktracker.service.TaskService;

import java.util.Scanner;

public class Main {

    private static final String DATABASE_URL =
            "jdbc:h2:mem:taskdb;DB_CLOSE_DELAY=-1";

    public static void main(String[] args) {

        TaskRepository repository =
                new TaskRepository(DATABASE_URL);

        TaskService service = new TaskService(repository);

        try (Scanner scanner = new Scanner(System.in)) {

            boolean running = true;

            while (running) {

                displayMenu();

                if (!scanner.hasNextLine()) {
                    break;
                }

                String choice = scanner.nextLine().trim();

                try {

                    switch (choice) {

                        case "1" -> {

                            System.out.print("Enter title: ");
                            String title = scanner.nextLine();

                            System.out.print("Enter description: ");
                            String description = scanner.nextLine();

                            Task task = service.addTask(
                                    title,
                                    description
                            );

                            System.out.println(
                                    "Task created. ID: "
                                            + task.getTaskId()
                            );
                        }

                        case "2" -> {

                            var tasks = service.getAllTasks();

                            if (tasks.isEmpty()) {
                                System.out.println("No tasks available.");
                            } else {
                                tasks.forEach(System.out::println);
                            }
                        }

                        case "3" -> {

                            System.out.print("Enter task ID: ");

                            int taskId = Integer.parseInt(
                                    scanner.nextLine().trim()
                            );

                            boolean completed =
                                    service.completeTask(taskId);

                            System.out.println(
                                    completed
                                            ? "Task completed successfully."
                                            : "Task not found or already completed."
                            );
                        }

                        case "4" -> {

                            System.out.print("Enter task ID: ");

                            int taskId = Integer.parseInt(
                                    scanner.nextLine().trim()
                            );

                            boolean deleted =
                                    service.deleteTask(taskId);

                            System.out.println(
                                    deleted
                                            ? "Task deleted successfully."
                                            : "Task not found."
                            );
                        }

                        case "5" -> {
                            System.out.println("Exiting application.");
                            running = false;
                        }

                        default ->
                                System.out.println("Invalid menu option.");
                    }

                } catch (NumberFormatException exception) {

                    System.out.println(
                            "Invalid task ID. Enter a number."
                    );

                } catch (IllegalArgumentException |
                         IllegalStateException exception) {

                    System.out.println(exception.getMessage());
                }
            }
        }
    }

    private static void displayMenu() {

        System.out.println("\n===== Employee Task Tracker =====");
        System.out.println("1. Add Task");
        System.out.println("2. View Tasks");
        System.out.println("3. Mark Task as Completed");
        System.out.println("4. Delete Task");
        System.out.println("5. Exit");
        System.out.print("Choose an option: ");
    }
}