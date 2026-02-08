package edu.ecu.taskmanager;

import edu.ecu.taskmanager.service.TaskManager;
import edu.ecu.taskmanager.ui.ConsoleUI;

import java.io.IOException;

/**
 * Main entry point for the Priority-Based Task Management System.
 */
public class Main {
    public static void main(String[] args) {
        TaskManager taskManager = new TaskManager();

        // Load existing tasks from file
        System.out.println("Loading tasks from file...");
        try {
            taskManager.loadTasks();
            System.out.println("✓ Tasks loaded successfully. Found " + taskManager.getTaskCount() + " task(s).\n");
        } catch (Exception e) {
            System.err.println("⚠ Warning: Could not load tasks: " + e.getMessage());
            System.out.println("Starting with empty task list.\n");
        }

        // Start the console UI
        ConsoleUI ui = new ConsoleUI(taskManager);
        ui.start();

        // Save tasks before exiting
        System.out.println("\nSaving tasks...");
        try {
            taskManager.saveTasks();
            System.out.println("✓ Tasks saved successfully.");
        } catch (IOException e) {
            System.err.println("❌ Error saving tasks: " + e.getMessage());
        }
    }
}
