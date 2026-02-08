package edu.ecu.taskmanager.service;

import edu.ecu.taskmanager.model.Priority;
import edu.ecu.taskmanager.model.Status;
import edu.ecu.taskmanager.model.Task;

import java.util.List;
import java.util.Map;
import java.util.OptionalDouble;

/**
 * Generates statistics and reports for tasks.
 */
public class TaskStatistics {
    private final TaskManager taskManager;

    public TaskStatistics(TaskManager taskManager) {
        this.taskManager = taskManager;
    }

    /**
     * Generates a comprehensive summary report.
     */
    public String generateSummaryReport() {
        StringBuilder report = new StringBuilder();
        report.append("\n");
        report.append("═══════════════════════════════════════════════════════════\n");
        report.append("                    TASK SUMMARY REPORT                    \n");
        report.append("═══════════════════════════════════════════════════════════\n\n");

        // Total tasks and completion rate
        int totalTasks = taskManager.getTaskCount();
        long completedTasks = taskManager.getAllTasks().stream()
                .filter(task -> task.getStatus() == Status.COMPLETED)
                .count();

        double completionPercentage = totalTasks > 0
                ? (completedTasks * 100.0 / totalTasks)
                : 0.0;

        report.append(String.format("Total Tasks: %d\n", totalTasks));
        report.append(String.format("Completed Tasks: %d\n", completedTasks));
        report.append(String.format("Completion Rate: %.1f%%\n\n", completionPercentage));

        // Average completion time
        OptionalDouble avgTime = taskManager.getAverageCompletionTime();
        if (avgTime.isPresent()) {
            report.append(String.format("Average Completion Time: %.1f days\n\n", avgTime.getAsDouble()));
        } else {
            report.append("Average Completion Time: N/A (no completed tasks)\n\n");
        }

        return report.toString();
    }

    /**
     * Displays tasks grouped by priority.
     */
    public String generatePriorityReport() {
        StringBuilder report = new StringBuilder();
        report.append("───────────────────────────────────────────────────────────\n");
        report.append("                  TASKS BY PRIORITY                        \n");
        report.append("───────────────────────────────────────────────────────────\n\n");

        Map<Priority, List<Task>> tasksByPriority = taskManager.getTasksByPriority();

        for (Priority priority : Priority.values()) {
            List<Task> tasks = tasksByPriority.getOrDefault(priority, List.of());
            report.append(String.format("▸ %s Priority: %d task(s)\n", priority, tasks.size()));

            if (!tasks.isEmpty()) {
                for (Task task : tasks) {
                    report.append(String.format("  • %s [%s] - Due: %s\n",
                            task.getTitle(),
                            task.getStatus(),
                            task.getDueDate()));
                }
            }
            report.append("\n");
        }

        return report.toString();
    }

    /**
     * Displays tasks grouped by status.
     */
    public String generateStatusReport() {
        StringBuilder report = new StringBuilder();
        report.append("───────────────────────────────────────────────────────────\n");
        report.append("                   TASKS BY STATUS                         \n");
        report.append("───────────────────────────────────────────────────────────\n\n");

        Map<Status, List<Task>> tasksByStatus = taskManager.getTasksByStatus();

        for (Status status : Status.values()) {
            List<Task> tasks = tasksByStatus.getOrDefault(status, List.of());
            report.append(String.format("▸ %s: %d task(s)\n", status, tasks.size()));

            if (!tasks.isEmpty()) {
                for (Task task : tasks) {
                    report.append(String.format("  • %s [%s] - Due: %s\n",
                            task.getTitle(),
                            task.getPriority(),
                            task.getDueDate()));
                }
            }
            report.append("\n");
        }

        return report.toString();
    }

    /**
     * Generates a complete report with all statistics.
     */
    public String generateCompleteReport() {
        return generateSummaryReport() +
                generatePriorityReport() +
                generateStatusReport();
    }
}
