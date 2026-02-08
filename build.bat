@echo off
REM Build script for Task Management System (Windows)

echo ======================================
echo Building Task Management System
echo ======================================

REM Create directories
if not exist "lib" mkdir lib
if not exist "bin" mkdir bin

REM Download Gson if not present
if not exist "lib\gson-2.10.1.jar" (
    echo Downloading Gson library...
    powershell -Command "Invoke-WebRequest -Uri 'https://repo1.maven.org/maven2/com/google/code/gson/gson/2.10.1/gson-2.10.1.jar' -OutFile 'lib\gson-2.10.1.jar'"
    if errorlevel 1 (
        echo ERROR: Failed to download Gson. Please download manually from:
        echo https://repo1.maven.org/maven2/com/google/code/gson/gson/2.10.1/gson-2.10.1.jar
        echo and place it in the lib folder.
        pause
        exit /b 1
    )
    echo Gson downloaded successfully.
)

echo Compiling Java source files...
javac -d bin -cp "lib\gson-2.10.1.jar" ^
    src\main\java\edu\ecu\taskmanager\model\*.java ^
    src\main\java\edu\ecu\taskmanager\service\*.java ^
    src\main\java\edu\ecu\taskmanager\ui\*.java ^
    src\main\java\edu\ecu\taskmanager\*.java

if errorlevel 1 (
    echo ERROR: Compilation failed!
    pause
    exit /b 1
)

echo.
echo ======================================
echo Build completed successfully!
echo ======================================
echo.
echo To run the application, use: run.bat
pause
