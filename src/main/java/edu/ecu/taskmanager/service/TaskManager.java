package edu.ecu.taskmanager.service;

import edu.ecu.taskmanager.model.Priority;
import edu.ecu.taskmanager.model.Status;
import edu.ecu.taskmanager.model.Task;

import java.io.IOException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Manages task operations using PriorityQueue data structure.
 */
public class TaskManager {
    private final PriorityQueue<Task> taskQueue;
    private final Map<String, Task> taskMap; // Fast lookup by ID
    private final TaskFileManager fileManager;

    public TaskManager() {
        this.taskQueue = new PriorityQueue<>();
        this.taskMap = new HashMap<>();
        this.fileManager = new TaskFileManager();
    }

    /**
     * Creates a new task and adds it to the system.
     */
    public Task createTask(String title, String description, Priority priority, LocalDate dueDate) {
        Task task = new Task(title, description, priority, dueDate);
        taskQueue.offer(task);
        taskMap.put(task.getId(), task);
        return task;
    }

    /**
     * Updates an existing task.
     */
    public boolean updateTask(String id, String title, String description,
            Priority priority, LocalDate dueDate, Status status) {
        Task task = taskMap.get(id);
        if (task == null) {
            return false;
        }

        // Remove from queue, update, and re-add (to maintain priority order)
        taskQueue.remove(task);

        task.setTitle(title);
        task.setDescription(description);
        task.setPriority(priority);
        task.setDueDate(dueDate);
        task.setStatus(status);

        taskQueue.offer(task);
        return true;
    }

    /**
     * Deletes a task by ID.
     */
    public boolean deleteTask(String id) {
        Task task = taskMap.remove(id);
        if (task != null) {
            taskQueue.remove(task);
            return true;
        }
        return false;
    }

    /**
     * Gets all tasks sorted by priority and due date.
     */
    public List<Task> getAllTasks() {
        return new ArrayList<>(taskQueue).stream()
                .sorted()
                .collect(Collectors.toList());
    }

    /**
     * Searches tasks by keyword in title or description.
     */
    public List<Task> searchTasks(String keyword) {
        String lowerKeyword = keyword.toLowerCase();
        return taskQueue.stream()
                .filter(task -> task.getTitle().toLowerCase().contains(lowerKeyword) ||
                        task.getDescription().toLowerCase().contains(lowerKeyword))
                .sorted()
                .collect(Collectors.toList());
    }

    /**
     * Filters tasks by status.
     */
    public List<Task> filterByStatus(Status status) {
        return taskQueue.stream()
                .filter(task -> task.getStatus() == status)
                .sorted()
                .collect(Collectors.toList());
    }

    /**
     * Filters tasks by priority.
     */
    public List<Task> filterByPriority(Priority priority) {
        return taskQueue.stream()
                .filter(task -> task.getPriority() == priority)
                .sorted()
                .collect(Collectors.toList());
    }

    /**
     * Filters tasks by date range.
     */
    public List<Task> filterByDateRange(LocalDate startDate, LocalDate endDate) {
        return taskQueue.stream()
                .filter(task -> !task.getDueDate().isBefore(startDate) &&
                        !task.getDueDate().isAfter(endDate))
                .sorted()
                .collect(Collectors.toList());
    }

    /**
     * Gets a task by ID.
     */
    public Task getTask(String id) {
        return taskMap.get(id);
    }

    /**
     * Gets total number of tasks.
     */
    public int getTaskCount() {
        return taskQueue.size();
    }

    /**
     * Saves all tasks to file.
     */
    public void saveTasks() throws IOException {
        fileManager.saveTasks(getAllTasks());
    }

    /**
     * Loads tasks from file.
     */
    public void loadTasks() {
        List<Task> tasks = fileManager.loadTasks();
        taskQueue.clear();
        taskMap.clear();

        for (Task task : tasks) {
            taskQueue.offer(task);
            taskMap.put(task.getId(), task);
        }
    }

    /**
     * Gets tasks grouped by priority.
     */
    public Map<Priority, List<Task>> getTasksByPriority() {
        return taskQueue.stream()
                .collect(Collectors.groupingBy(Task::getPriority));
    }

    /**
     * Gets tasks grouped by status.
     */
    public Map<Status, List<Task>> getTasksByStatus() {
        return taskQueue.stream()
                .collect(Collectors.groupingBy(Task::getStatus));
    }

    /**
     * Calculates average completion time in days.
     */
    public OptionalDouble getAverageCompletionTime() {
        return taskQueue.stream()
                .filter(task -> task.getStatus() == Status.COMPLETED)
                .mapToLong(task -> ChronoUnit.DAYS.between(task.getCreatedDate(), LocalDate.now()))
                .average();
    }
}
