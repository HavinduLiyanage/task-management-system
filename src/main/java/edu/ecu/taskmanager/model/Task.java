package edu.ecu.taskmanager.model;

import java.time.LocalDate;
import java.util.UUID;

public class Task implements Comparable<Task> {
    private final String id;
    private String title;
    private String description;
    private Priority priority;
    private LocalDate dueDate;
    private Status status;
    private final LocalDate createdDate;
    private LocalDate completedDate;

    public Task(String title, String description, Priority priority, LocalDate dueDate) {
        this.id = UUID.randomUUID().toString();
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.dueDate = dueDate;
        this.status = Status.PENDING;
        this.createdDate = LocalDate.now();
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Priority getPriority() {
        return priority;
    }

    public void setPriority(Priority priority) {
        this.priority = priority;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
        if (status == Status.COMPLETED) {
            this.completedDate = LocalDate.now();
        } else {
            this.completedDate = null;
        }
    }

    public LocalDate getCreatedDate() {
        return createdDate;
    }

    public LocalDate getCompletedDate() {
        return completedDate;
    }

    @Override
    public int compareTo(Task other) {
        // First compare by priority value (lower value = higher priority)
        int priorityComparison = Integer.compare(this.priority.getValue(), other.priority.getValue());
        if (priorityComparison != 0) {
            return priorityComparison;
        }
        // Then by due date
        return this.dueDate.compareTo(other.dueDate);
    }

    @Override
    public String toString() {
        return "Task{" +
                "id='" + id + '\'' +
                ", title='" + title + '\'' +
                ", priority=" + priority +
                ", status=" + status +
                ", dueDate=" + dueDate +
                '}';
    }
}
