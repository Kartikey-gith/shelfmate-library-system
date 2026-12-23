@echo off
echo Building ShelfMate...

:: Check if MySQL JDBC driver is present
if not exist "mysql-connector-j-8.0.xx.jar" (
    echo ERROR: MySQL JDBC driver not found!
    echo Please download mysql-connector-j-8.0.xx.jar and place it in this directory
    pause
    exit /b 1
)

:: Compile with MySQL JDBC driver
echo Compiling...
javac -cp ".;mysql-connector-j-8.0.xx.jar" src/*.java

if %ERRORLEVEL% NEQ 0 (
    echo Compilation failed!
    pause
    exit /b 1
)

echo Compilation successful!

:: Run the application
echo Starting ShelfMate...
java -cp ".;mysql-connector-j-8.0.xx.jar" Main

pause