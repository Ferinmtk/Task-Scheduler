package scheduler;

import java.util.*;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.io.*;

/**
 * Scheduler class - handles task management and calendar display.
 * Features:
 *  - Add, view, delete, save, and load tasks
 *  - Display tasks in daily, weekly, or monthly calendar view
 */
public class Scheduler {
    // Store all tasks in a dynamic list
    private List<Task> tasks = new ArrayList<>();

    /**
     * Adds a new task based on user input.
     */
    public void addTask(Scanner scanner) {
        try {
            System.out.print("Enter task name: ");
            String name = scanner.nextLine();

            System.out.print("Enter due date and time (yyyy-MM-dd HH:mm): ");
            String dateInput = scanner.nextLine();
            LocalDateTime dueDate = LocalDateTime.parse(dateInput, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));

            System.out.print("Enter priority (High/Medium/Low): ");
            String priority = scanner.nextLine();

            tasks.add(new Task(name, dueDate, priority));
            System.out.println(" Task added!");
        } catch (Exception e) {
            System.out.println(" Invalid input. Please try again.");
        }
    }

    /**
     * Displays all tasks sorted by due date.
     */
    public void viewTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks available.");
            return;
        }
        tasks.sort(Comparator.comparing(Task::getDueDate));
        System.out.println("\n--- Task List ---");
        for (Task t : tasks) {
            System.out.println(t);
        }
    }

    /**
     * Deletes a task by name.
     */
    public void deleteTask(Scanner scanner) {
        viewTasks();
        if (tasks.isEmpty()) return;

        System.out.print("Enter task name to delete: ");
        String name = scanner.nextLine();

        boolean removed = tasks.removeIf(t -> t.getName().equalsIgnoreCase(name));
        System.out.println(removed ? " Task deleted." : " Task not found.");
    }

    /**
     * Saves tasks to a CSV file.
     */
    public void saveTasks() {
        try (PrintWriter writer = new PrintWriter(new FileWriter("tasks.csv"))) {
            for (Task t : tasks) {
                writer.println(t.getName() + "," + t.getDueDate() + "," + t.getPriority());
            }
            System.out.println(" Tasks saved to tasks.csv");
        } catch (IOException e) {
            System.out.println(" Error saving tasks.");
        }
    }

    /**
     * Loads tasks from the CSV file.
     */
    public void loadTasks() {
        try (BufferedReader reader = new BufferedReader(new FileReader("tasks.csv"))) {
            tasks.clear();
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                LocalDateTime dt = LocalDateTime.parse(parts[1]);
                tasks.add(new Task(parts[0], dt, parts[2]));
            }
            System.out.println(" Tasks loaded from file.");
        } catch (IOException e) {
            System.out.println(" Error loading tasks.");
        }
    }

    /**
     * Displays the calendar view with options for day, week, or month.
     */
    public void displayCalendar(Scanner scanner) {
        if (tasks.isEmpty()) {
            System.out.println("No tasks available.");
            return;
        }

        System.out.println("\n--- Calendar View ---");
        System.out.println("1. Daily View");
        System.out.println("2. Weekly View");
        System.out.println("3. Monthly View");
        System.out.print("Choose view type: ");
        int viewType = scanner.nextInt();
        scanner.nextLine();

        LocalDate today = LocalDate.now();
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

        switch (viewType) {
            case 1 -> { // 🔹 Daily View
                System.out.println("\n Tasks for " + today);
                tasks.stream()
                        .filter(t -> t.getDueDate().toLocalDate().isEqual(today))
                        .sorted(Comparator.comparing(Task::getDueDate))
                        .forEach(t -> System.out.println(" - " + t));
            }
            case 2 -> { // 🔹 Weekly View
                LocalDate endOfWeek = today.plusDays(7);
                System.out.println("\n Tasks for " + today + " → " + endOfWeek);
                tasks.stream()
                        .filter(t -> !t.getDueDate().toLocalDate().isBefore(today)
                                && !t.getDueDate().toLocalDate().isAfter(endOfWeek))
                        .sorted(Comparator.comparing(Task::getDueDate))
                        .forEach(t -> System.out.println(" - " + t));
            }
            case 3 -> { // 🔹 Monthly View
                YearMonth currentMonth = YearMonth.now();
                System.out.println("\n Tasks for " + currentMonth.getMonth());
                tasks.stream()
                        .filter(t -> YearMonth.from(t.getDueDate()).equals(currentMonth))
                        .sorted(Comparator.comparing(Task::getDueDate))
                        .forEach(t -> System.out.println(" - " + t));
            }
            default -> System.out.println(" Invalid option.");
        }
    }
}

