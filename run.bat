@echo off
REM Run script for Task Management System (Windows)

echo ======================================
echo Priority-Based Task Management System
echo ======================================
echo.

if not exist "bin" (
    echo ERROR: Application not built yet!
    echo Please run build.bat first.
    pause
    exit /b 1
)

if not exist "lib\gson-2.10.1.jar" (
    echo ERROR: Gson library not found!
    echo Please run build.bat first.
    pause
    exit /b 1
)

java -cp "bin;lib\gson-2.10.1.jar" edu.ecu.taskmanager.Main

echo.
pause
