package edu.ecu.taskmanager.service;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import edu.ecu.taskmanager.model.Task;

import java.io.*;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Handles file I/O operations for task persistence using JSON format.
 */
public class TaskFileManager {
    private final String dataFile;
    private static final String DEFAULT_DATA_FILE = "tasks.json";
    private static final String BACKUP_FILE = "tasks_backup.json";
    private final Gson gson;

    public TaskFileManager() {
        this(DEFAULT_DATA_FILE);
    }

    public TaskFileManager(String dataFile) {
        this.dataFile = dataFile;
        this.gson = new GsonBuilder()
                .setPrettyPrinting()
                .registerTypeAdapter(LocalDate.class, new LocalDateAdapter())
                .create();
    }

    /**
     * Saves tasks to JSON file.
     * 
     * @param tasks List of tasks to save
     * @throws IOException if file operation fails
     */
    public void saveTasks(List<Task> tasks) throws IOException {
        // Create backup before saving
        createBackup();

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(this.dataFile))) {
            String json = gson.toJson(tasks);
            writer.write(json);
        }
    }

    /**
     * Loads tasks from JSON file.
     * 
     * @return List of tasks, or empty list if file doesn't exist
     */
    public List<Task> loadTasks() {
        File file = new File(this.dataFile);
        if (!file.exists()) {
            return new ArrayList<>();
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(this.dataFile))) {
            Type taskListType = new TypeToken<ArrayList<Task>>() {
            }.getType();
            List<Task> tasks = gson.fromJson(reader, taskListType);
            return tasks != null ? tasks : new ArrayList<>();
        } catch (IOException e) {
            System.err.println("Error loading tasks: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    /**
     * Creates a backup copy of the current data file.
     */
    private void createBackup() {
        File dataFile = new File(this.dataFile);
        if (dataFile.exists()) {
            try {
                Files.copy(dataFile.toPath(),
                        new File(BACKUP_FILE).toPath(),
                        StandardCopyOption.REPLACE_EXISTING);
            } catch (IOException e) {
                System.err.println("Warning: Could not create backup: " + e.getMessage());
            }
        }
    }

    /**
     * Custom adapter for LocalDate serialization/deserialization.
     */
    private static class LocalDateAdapter extends com.google.gson.TypeAdapter<LocalDate> {
        @Override
        public void write(com.google.gson.stream.JsonWriter out, LocalDate value) throws IOException {
            out.value(value != null ? value.toString() : null);
        }

        @Override
        public LocalDate read(com.google.gson.stream.JsonReader in) throws IOException {
            String dateStr = in.nextString();
            return dateStr != null ? LocalDate.parse(dateStr) : null;
        }
    }
}
