# Priority-Based Task Management System

## Overview
A console-based task management application.

The system automatically organizes tasks using Java's **PriorityQueue** data structure, ensuring high-priority tasks are always displayed first, with secondary sorting by due date.

## Features

### Core Functionality
- ✅ **Task Management**: Create, update, delete, and view tasks
- 🎯 **Priority-Based Organization**: Automatic sorting using PriorityQueue
  - HIGH priority tasks appear first
  - Secondary sorting by due date
  - Custom comparator for multi-criteria sorting
- 💾 **Data Persistence**: Save/load tasks to/from JSON files
  - Automatic backup before modifications
  - JSON format for human-readable storage
- 🔍 **Search & Filter**: 
  - Search by keyword in title or description
  - Filter by status (PENDING, IN_PROGRESS, COMPLETED)
  - Filter by priority (HIGH, MEDIUM, LOW)
  - Filter by date range
- 📊 **Statistics & Reporting**:
  - Summary reports (total tasks, completion percentage)
  - Tasks grouped by priority or status
  - Average completion time calculations
  - Formatted output displays



## Tech Stack
- **Language**: Java 21
- **Build Tool**: Maven 3.9.5 (optional)
- **Testing**: JUnit 5.10
- **JSON Library**: Gson 2.10.1

## Quick Start

### Prerequisites
- Java 21 or higher installed
- (Optional) Maven 3.9.5+ for building with Maven

### Option 1: Using Build Scripts (Windows - Easiest)

1. **Build the application:**
   ```batch
   build.bat
   ```
   This automatically downloads Gson and compiles all source files.

2. **Run the application:**
   ```batch
   run.bat
   ```

### Option 2: Using Maven (All Platforms)

1. **Build:**
   ```bash
   mvn clean compile
   ```

2. **Run:**
   ```bash
   mvn exec:java
   ```

### Option 3: Manual Build

1. **Download Gson** (version 2.10.1) from Maven Central and place in `lib/` folder

2. **Compile:**
   ```bash
   # Windows
   javac -d bin -cp "lib\gson-2.10.1.jar" src\main\java\edu\ecu\taskmanager\**\*.java
   
   # Linux/Mac
   javac -d bin -cp "lib/gson-2.10.1.jar" src/main/java/edu/ecu/taskmanager/**/*.java
   ```

3. **Run:**
   ```bash
   # Windows
   java -cp "bin;lib\gson-2.10.1.jar" edu.ecu.taskmanager.Main
   
   # Linux/Mac
   java -cp "bin:lib/gson-2.10.1.jar" edu.ecu.taskmanager.Main
   ```

## Project Structure

```
task-management-system/
├── src/main/java/edu/ecu/taskmanager/
│   ├── model/
│   │   ├── Task.java           # Task entity with Comparable implementation
│   │   ├── Priority.java       # Priority enum (HIGH, MEDIUM, LOW)
│   │   └── Status.java         # Status enum (PENDING, IN_PROGRESS, COMPLETED)
│   ├── service/
│   │   ├── TaskManager.java    # Core task management with PriorityQueue
│   │   ├── TaskFileManager.java # JSON persistence and backup
│   │   └── TaskStatistics.java # Report generation
│   ├── ui/
│   │   └── ConsoleUI.java      # Interactive console interface
│   └── Main.java               # Application entry point
├── lib/
│   └── gson-2.10.1.jar        # JSON library (downloaded by build scripts)
├── pom.xml                    # Maven configuration
├── build.bat                  # Windows build script
├── run.bat                    # Windows run script
├── USER_GUIDE.md             # Complete user documentation
└── README.md                 # This file
```

## Usage Examples

### Creating a Task
```
1. Create New Task
Title: Implement user authentication
Description: Add JWT-based authentication to the API
Priority: 1 (HIGH)
Due Date: 2026-02-15
```

### Viewing Tasks
Tasks are automatically sorted by priority (HIGH → MEDIUM → LOW) and then by due date.

### Searching & Filtering
- Search by keyword: "authentication"
- Filter by status: IN_PROGRESS
- Filter by priority: HIGH
- Filter by date range: 2026-02-01 to 2026-02-28

### Generating Reports
Get insights including:
- Total tasks and completion rate
- Tasks grouped by priority
- Tasks grouped by status
- Average completion time

## Documentation

- **[USER_GUIDE.md](USER_GUIDE.md)**: Comprehensive guide with:
  - Detailed feature explanations
  - Step-by-step instructions
  - Examples and screenshots
  - Troubleshooting tips
  - Best practices

## Data Persistence

- Tasks are saved to `tasks.json` in JSON format
- Automatic backup file: `tasks_backup.json`
- Data is loaded automatically on startup
- Data is saved automatically on exit

## Key Design Patterns

1. **PriorityQueue Implementation**
   - Custom Comparator for multi-criteria sorting
   - Automatic heap-based organization
   - Efficient O(log n) insertions

2. **Service Layer Pattern**
   - Separation of concerns (Model, Service, UI)
   - Business logic isolated from presentation

3. **Repository Pattern**
   - TaskFileManager handles all persistence
   - Abstract file operations from business logic

## Testing

Run tests with Maven:
```bash
mvn test
```

## Contributing

Feel free to:
- Extend functionality (e.g., add tags, categories)
- Improve the UI (e.g., colors, formatting)
- Add new report types

## License

This project is open source.

