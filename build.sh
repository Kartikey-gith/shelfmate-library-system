#!/bin/bash

echo "Building ShelfMate..."

# Check if MySQL JDBC driver is present
if [ ! -f "mysql-connector-j-8.0.xx.jar" ]; then
    echo "ERROR: MySQL JDBC driver not found!"
    echo "Please download mysql-connector-j-8.0.xx.jar and place it in this directory"
    exit 1
fi

# Compile with MySQL JDBC driver
echo "Compiling..."
javac -cp ".:mysql-connector-j-8.0.xx.jar" src/*.java

if [ $? -ne 0 ]; then
    echo "Compilation failed!"
    exit 1
fi

echo "Compilation successful!"

# Run the application
echo "Starting ShelfMate..."
java -cp ".:mysql-connector-j-8.0.xx.jar" Main