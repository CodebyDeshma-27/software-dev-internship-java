package taskmanager;

import java.util.ArrayList;
import java.util.Scanner;
import storage.FileManager;

public class TaskManager {

    private static ArrayList<Task> tasks = FileManager.loadTasks();
    private static Scanner scanner = new Scanner(System.in);

    public static void start() {

        int choice;

        do {

            System.out.println("\n=====================================");
            System.out.println("         TASK MANAGER");
            System.out.println("=====================================");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Update Task");
            System.out.println("4. Delete Task");
            System.out.println("5. Back to Main Menu");
            System.out.print("Enter choice: ");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    addTask();
                    break;

                case 2:
                    viewTasks();
                    break;

                case 3:
                    updateTask();
                    break;

                case 4:
                    deleteTask();
                    break;

                case 5:
                    System.out.println("Returning...");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 5);

    }

    private static void addTask() {

        System.out.print("Task ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Title: ");
        String title = scanner.nextLine();

        System.out.print("Description: ");
        String description = scanner.nextLine();

        System.out.print("Status (Pending/In Progress/Completed): ");
        String status = scanner.nextLine();

        tasks.add(new Task(id, title, description, status));
   

FileManager.saveTasks(tasks);

System.out.println("Task Added Successfully!");

        System.out.println("Task Added Successfully!");

    }

    private static void viewTasks() {

        if (tasks.isEmpty()) {

            System.out.println("No Tasks Available.");
            return;

        }

        for (Task task : tasks) {
            System.out.println(task);
        }

    }

    private static void updateTask() {

        System.out.print("Enter Task ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        for (Task task : tasks) {

            if (task.getId() == id) {

                System.out.print("New Title: ");
                task.setTitle(scanner.nextLine());

                System.out.print("New Description: ");
                task.setDescription(scanner.nextLine());

                System.out.print("New Status: ");
                task.setStatus(scanner.nextLine());
                FileManager.saveTasks(tasks);

                System.out.println("Task Updated Successfully!");
                return;
            }

        }

        System.out.println("Task Not Found.");

    }

    private static void deleteTask() {

        System.out.print("Enter Task ID: ");
        int id = scanner.nextInt();

        for (Task task : tasks) {

            if (task.getId() == id) {

                tasks.remove(task);
                FileManager.saveTasks(tasks);
                System.out.println("Task Deleted Successfully!");
                return;

            }

        }

        System.out.println("Task Not Found.");

    }

}