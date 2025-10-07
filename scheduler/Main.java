package scheduler;

import java.util.Scanner;

/**
 * Main entry point for the Task Scheduler program.
 * Provides a simple menu to interact with the Scheduler class.
 */
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Scheduler scheduler = new Scheduler();

        while (true) {
            System.out.println("\n=== TASK SCHEDULER ===");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Delete Task");
            System.out.println("4. Display Calendar");
            System.out.println("5. Save Tasks to File");
            System.out.println("6. Load Tasks from File");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid choice. Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1 -> scheduler.addTask(scanner);
                case 2 -> scheduler.viewTasks();
                case 3 -> scheduler.deleteTask(scanner);
                case 4 -> scheduler.displayCalendar(scanner);
                case 5 -> scheduler.saveTasks();
                case 6 -> scheduler.loadTasks();
                case 0 -> {
                    System.out.println("Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid option. Try again.");
            }
        }
    }
}

