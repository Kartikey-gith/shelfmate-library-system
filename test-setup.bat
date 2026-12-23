@echo off
echo Testing ShelfMate setup...

:: Check Java
echo Checking Java...
java -version
echo.

:: Check MySQL Connector
if not exist "mysql-connector-j-8.0.xx.jar" (
    echo ERROR: MySQL JDBC driver not found!
    echo Please download mysql-connector-j-8.0.xx.jar and place it in this directory
    pause
    exit /b 1
)
echo MySQL JDBC driver found
echo.

:: Test compilation
echo Testing compilation...
javac -cp ".;mysql-connector-j-8.0.xx.jar" src/*.java
if %ERRORLEVEL% NEQ 0 (
    echo Compilation failed!
    pause
    exit /b 1
)
echo Compilation successful!
echo.

echo Setup complete!
echo.
echo Next steps:
echo 1. Start MySQL server
echo 2. Create database: CREATE DATABASE shelfmate;
echo 3. Update Main.java with your MySQL credentials if needed
echo 4. Run: java -cp ".;mysql-connector-j-8.0.xx.jar" Main

pause