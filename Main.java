import java.util.List;
import java.util.Scanner;

public class Main {
    private static TaskManager taskManager = new TaskManager();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;

        System.out.println("=== Welcome to the To-Do List App ===");

        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    addTask();
                    break;
                case "2":
                    viewTasks();
                    break;
                case "3":
                    updateTask();
                    break;
                case "4":
                    markCompleted();
                    break;
                case "5":
                    deleteTask();
                    break;
                case "6":
                    running = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n--- Menu ---");
        System.out.println("1. Add Task");
        System.out.println("2. View Tasks");
        System.out.println("3. Update Task");
        System.out.println("4. Mark Task Completed");
        System.out.println("5. Delete Task");
        System.out.println("6. Exit");
        System.out.print("Enter your choice: ");
    }

    private static void addTask() {
        System.out.print("Enter task title: ");
        String title = scanner.nextLine();
        System.out.print("Enter task description: ");
        String description = scanner.nextLine();

        Task task = taskManager.addTask(title, description);
        System.out.println("Task added successfully with ID: " + task.getId());
    }

    private static void viewTasks() {
        List<Task> tasks = taskManager.getAllTasks();
        if (tasks.isEmpty()) {
            System.out.println("No tasks found.");
            return;
        }
        System.out.println("\n--- Your Tasks ---");
        for (Task task : tasks) {
            System.out.println(task);
        }
    }

    private static void updateTask() {
        System.out.print("Enter task ID to update: ");
        int id = readInt();
        if (id == -1) return;

        System.out.print("Enter new title (leave blank to keep unchanged): ");
        String title = scanner.nextLine();
        System.out.print("Enter new description (leave blank to keep unchanged): ");
        String description = scanner.nextLine();

        boolean updated = taskManager.updateTask(id, title, description);
        System.out.println(updated ? "Task updated successfully." : "Task ID not found.");
    }

    private static void markCompleted() {
        System.out.print("Enter task ID to mark as completed: ");
        int id = readInt();
        if (id == -1) return;

        boolean marked = taskManager.markCompleted(id);
        System.out.println(marked ? "Task marked as completed." : "Task ID not found.");
    }

    private static void deleteTask() {
        System.out.print("Enter task ID to delete: ");
        int id = readInt();
        if (id == -1) return;

        boolean deleted = taskManager.deleteTask(id);
        System.out.println(deleted ? "Task deleted successfully." : "Task ID not found.");
    }

    private static int readInt() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid number entered.");
            return -1;
        }
    }
}
