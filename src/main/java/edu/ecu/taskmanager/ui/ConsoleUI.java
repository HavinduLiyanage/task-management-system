package edu.ecu.taskmanager.ui;

import edu.ecu.taskmanager.model.Priority;
import edu.ecu.taskmanager.model.Status;
import edu.ecu.taskmanager.model.Task;
import edu.ecu.taskmanager.service.TaskManager;
import edu.ecu.taskmanager.service.TaskStatistics;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

/**
 * Console-based user interface for task management.
 */
public class ConsoleUI {
    private final TaskManager taskManager;
    private final TaskStatistics statistics;
    private final Scanner scanner;

    public ConsoleUI(TaskManager taskManager) {
        this.taskManager = taskManager;
        this.statistics = new TaskStatistics(taskManager);
        this.scanner = new Scanner(System.in);
    }

    /**
     * Starts the interactive console interface.
     */
    public void start() {
        System.out.println("\n╔═══════════════════════════════════════════════════════════╗");
        System.out.println("║      PRIORITY-BASED TASK MANAGEMENT SYSTEM               ║");
        System.out.println("╚═══════════════════════════════════════════════════════════╝\n");

        boolean running = true;
        while (running) {
            displayMenu();
            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1 -> createTask();
                case 2 -> viewAllTasks();
                case 3 -> updateTask();
                case 4 -> deleteTask();
                case 5 -> searchTasks();
                case 6 -> filterTasks();
                case 7 -> generateReports();
                case 8 -> running = false;
                default -> System.out.println("❌ Invalid choice. Please try again.\n");
            }
        }

        System.out.println("\n👋 Thank you for using Task Management System!");
    }

    /**
     * Displays the main menu.
     */
    private void displayMenu() {
        System.out.println("┌───────────────────────────────────────────────────────────┐");
        System.out.println("│                      MAIN MENU                           │");
        System.out.println("├───────────────────────────────────────────────────────────┤");
        System.out.println("│  1. Create New Task                                      │");
        System.out.println("│  2. View All Tasks                                       │");
        System.out.println("│  3. Update Task                                          │");
        System.out.println("│  4. Delete Task                                          │");
        System.out.println("│  5. Search Tasks                                         │");
        System.out.println("│  6. Filter Tasks                                         │");
        System.out.println("│  7. Generate Reports                                     │");
        System.out.println("│  8. Exit                                                 │");
        System.out.println("└───────────────────────────────────────────────────────────┘\n");
    }

    /**
     * Creates a new task with user input.
     */
    private void createTask() {
        System.out.println("\n▸ CREATE NEW TASK");
        System.out.println("─────────────────────────────────────────────────────────────");

        String title = readString("Title: ");
        String description = readString("Description: ");
        Priority priority = readPriority();
        LocalDate dueDate = readDate("Due Date (YYYY-MM-DD): ");

        Task task = taskManager.createTask(title, description, priority, dueDate);
        System.out.println("✓ Task created successfully!");
        System.out.println("  ID: " + task.getId());
        System.out.println("  Title: " + task.getTitle());
        System.out.println("  Priority: " + task.getPriority());
        System.out.println("  Due Date: " + task.getDueDate());
        System.out.println();
    }

    /**
     * Displays all tasks sorted by priority and due date.
     */
    private void viewAllTasks() {
        System.out.println("\n▸ ALL TASKS (Sorted by Priority & Due Date)");
        System.out.println("─────────────────────────────────────────────────────────────");

        List<Task> tasks = taskManager.getAllTasks();

        if (tasks.isEmpty()) {
            System.out.println("No tasks found.\n");
            return;
        }

        displayTaskList(tasks);
    }

    /**
     * Updates an existing task.
     */
    private void updateTask() {
        System.out.println("\n▸ UPDATE TASK");
        System.out.println("─────────────────────────────────────────────────────────────");

        String id = readString("Enter Task ID: ");
        Task task = taskManager.getTask(id);

        if (task == null) {
            System.out.println("❌ Task not found.\n");
            return;
        }

        System.out.println("\nCurrent Task Details:");
        displaySingleTask(task);

        System.out.println("\nEnter new values (press Enter to keep current value):");

        String title = readStringOptional("Title [" + task.getTitle() + "]: ", task.getTitle());
        String description = readStringOptional("Description [" + task.getDescription() + "]: ", task.getDescription());
        Priority priority = readPriorityOptional(task.getPriority());
        LocalDate dueDate = readDateOptional("Due Date [" + task.getDueDate() + "]: ", task.getDueDate());
        Status status = readStatus(task.getStatus());

        boolean updated = taskManager.updateTask(id, title, description, priority, dueDate, status);

        if (updated) {
            System.out.println("✓ Task updated successfully!\n");
        } else {
            System.out.println("❌ Failed to update task.\n");
        }
    }

    /**
     * Deletes a task.
     */
    private void deleteTask() {
        System.out.println("\n▸ DELETE TASK");
        System.out.println("─────────────────────────────────────────────────────────────");

        String id = readString("Enter Task ID: ");
        Task task = taskManager.getTask(id);

        if (task == null) {
            System.out.println("❌ Task not found.\n");
            return;
        }

        System.out.println("\nTask to be deleted:");
        displaySingleTask(task);

        String confirm = readString("Are you sure you want to delete this task? (yes/no): ");

        if (confirm.equalsIgnoreCase("yes") || confirm.equalsIgnoreCase("y")) {
            boolean deleted = taskManager.deleteTask(id);
            if (deleted) {
                System.out.println("✓ Task deleted successfully!\n");
            } else {
                System.out.println("❌ Failed to delete task.\n");
            }
        } else {
            System.out.println("Deletion cancelled.\n");
        }
    }

    /**
     * Searches tasks by keyword.
     */
    private void searchTasks() {
        System.out.println("\n▸ SEARCH TASKS");
        System.out.println("─────────────────────────────────────────────────────────────");

        String keyword = readString("Enter search keyword: ");
        List<Task> results = taskManager.searchTasks(keyword);

        if (results.isEmpty()) {
            System.out.println("No tasks found matching '" + keyword + "'.\n");
        } else {
            System.out.println("\nSearch Results (" + results.size() + " task(s) found):");
            displayTaskList(results);
        }
    }

    /**
     * Filters tasks by various criteria.
     */
    private void filterTasks() {
        System.out.println("\n▸ FILTER TASKS");
        System.out.println("─────────────────────────────────────────────────────────────");
        System.out.println("Filter by:");
        System.out.println("  1. Status");
        System.out.println("  2. Priority");
        System.out.println("  3. Date Range");
        System.out.println();

        int choice = readInt("Enter your choice: ");
        List<Task> results = null;

        switch (choice) {
            case 1 -> {
                Status status = readStatus(null);
                results = taskManager.filterByStatus(status);
                System.out.println("\nTasks with status " + status + ":");
            }
            case 2 -> {
                Priority priority = readPriority();
                results = taskManager.filterByPriority(priority);
                System.out.println("\nTasks with priority " + priority + ":");
            }
            case 3 -> {
                LocalDate startDate = readDate("Start Date (YYYY-MM-DD): ");
                LocalDate endDate = readDate("End Date (YYYY-MM-DD): ");
                results = taskManager.filterByDateRange(startDate, endDate);
                System.out.println("\nTasks between " + startDate + " and " + endDate + ":");
            }
            default -> {
                System.out.println("❌ Invalid choice.\n");
                return;
            }
        }

        if (results.isEmpty()) {
            System.out.println("No tasks found.\n");
        } else {
            displayTaskList(results);
        }
    }

    /**
     * Generates and displays reports.
     */
    private void generateReports() {
        System.out.println("\n▸ GENERATE REPORTS");
        System.out.println("─────────────────────────────────────────────────────────────");
        System.out.println("  1. Summary Report");
        System.out.println("  2. Tasks by Priority");
        System.out.println("  3. Tasks by Status");
        System.out.println("  4. Complete Report (All)");
        System.out.println();

        int choice = readInt("Enter your choice: ");

        switch (choice) {
            case 1 -> System.out.println(statistics.generateSummaryReport());
            case 2 -> System.out.println(statistics.generatePriorityReport());
            case 3 -> System.out.println(statistics.generateStatusReport());
            case 4 -> System.out.println(statistics.generateCompleteReport());
            default -> System.out.println("❌ Invalid choice.\n");
        }
    }

    /**
     * Displays a list of tasks in a formatted table.
     */
    private void displayTaskList(List<Task> tasks) {
        System.out.println();
        System.out.println("┌────────────────────────────────────────────────────────────────────────────────┐");
        System.out.printf("│ %-10s │ %-20s │ %-12s │ %-12s │ %-12s │%n",
                "Priority", "Title", "Status", "Due Date", "ID");
        System.out.println("├────────────────────────────────────────────────────────────────────────────────┤");

        for (Task task : tasks) {
            String truncatedTitle = task.getTitle().length() > 20
                    ? task.getTitle().substring(0, 17) + "..."
                    : task.getTitle();
            String truncatedId = task.getId().substring(0, 8) + "...";

            System.out.printf("│ %-10s │ %-20s │ %-12s │ %-12s │ %-12s │%n",
                    task.getPriority(),
                    truncatedTitle,
                    task.getStatus(),
                    task.getDueDate(),
                    truncatedId);
        }

        System.out.println("└────────────────────────────────────────────────────────────────────────────────┘");
        System.out.println("Total: " + tasks.size() + " task(s)\n");
    }

    /**
     * Displays a single task with full details.
     */
    private void displaySingleTask(Task task) {
        System.out.println("  ID: " + task.getId());
        System.out.println("  Title: " + task.getTitle());
        System.out.println("  Description: " + task.getDescription());
        System.out.println("  Priority: " + task.getPriority());
        System.out.println("  Status: " + task.getStatus());
        System.out.println("  Due Date: " + task.getDueDate());
        System.out.println("  Created: " + task.getCreatedDate());
    }

    // ========== Input Helper Methods ==========

    private String readString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private String readStringOptional(String prompt, String defaultValue) {
        String input = readString(prompt);
        return input.isEmpty() ? defaultValue : input;
    }

    private int readInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String input = scanner.nextLine().trim();
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("❌ Invalid number. Please try again.");
            }
        }
    }

    private Priority readPriority() {
        System.out.println("Priority:");
        System.out.println("  1. HIGH");
        System.out.println("  2. MEDIUM");
        System.out.println("  3. LOW");

        while (true) {
            int choice = readInt("Select priority: ");
            switch (choice) {
                case 1 -> {
                    return Priority.HIGH;
                }
                case 2 -> {
                    return Priority.MEDIUM;
                }
                case 3 -> {
                    return Priority.LOW;
                }
                default -> System.out.println("❌ Invalid choice. Please select 1-3.");
            }
        }
    }

    private Priority readPriorityOptional(Priority defaultValue) {
        System.out.println("Priority [" + defaultValue + "]:");
        System.out.println("  1. HIGH");
        System.out.println("  2. MEDIUM");
        System.out.println("  3. LOW");
        System.out.println("  (Press Enter to keep current)");

        System.out.print("Select priority: ");
        String input = scanner.nextLine().trim();

        if (input.isEmpty()) {
            return defaultValue;
        }

        try {
            int choice = Integer.parseInt(input);
            return switch (choice) {
                case 1 -> Priority.HIGH;
                case 2 -> Priority.MEDIUM;
                case 3 -> Priority.LOW;
                default -> defaultValue;
            };
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }

    private Status readStatus(Status defaultValue) {
        System.out.println("Status" + (defaultValue != null ? " [" + defaultValue + "]" : "") + ":");
        System.out.println("  1. PENDING");
        System.out.println("  2. IN_PROGRESS");
        System.out.println("  3. COMPLETED");
        if (defaultValue != null) {
            System.out.println("  (Press Enter to keep current)");
        }

        System.out.print("Select status: ");
        String input = scanner.nextLine().trim();

        if (input.isEmpty() && defaultValue != null) {
            return defaultValue;
        }

        try {
            int choice = Integer.parseInt(input);
            return switch (choice) {
                case 1 -> Status.PENDING;
                case 2 -> Status.IN_PROGRESS;
                case 3 -> Status.COMPLETED;
                default -> defaultValue != null ? defaultValue : Status.PENDING;
            };
        } catch (NumberFormatException e) {
            return defaultValue != null ? defaultValue : Status.PENDING;
        }
    }

    private LocalDate readDate(String prompt) {
        while (true) {
            try {
                String input = readString(prompt);
                return LocalDate.parse(input);
            } catch (DateTimeParseException e) {
                System.out.println("❌ Invalid date format. Please use YYYY-MM-DD (e.g., 2026-02-15).");
            }
        }
    }

    private LocalDate readDateOptional(String prompt, LocalDate defaultValue) {
        try {
            String input = readString(prompt);
            return input.isEmpty() ? defaultValue : LocalDate.parse(input);
        } catch (DateTimeParseException e) {
            System.out.println("❌ Invalid date format. Keeping current value.");
            return defaultValue;
        }
    }
}
