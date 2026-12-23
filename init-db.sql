-- ShelfMate Database Initialization Script

-- Create database if it doesn't exist
CREATE DATABASE IF NOT EXISTS shelfmate;
USE shelfmate;

-- Create books table
CREATE TABLE IF NOT EXISTS books (
    id INT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    author VARCHAR(255) NOT NULL,
    publish_year VARCHAR(4),
    status VARCHAR(20) DEFAULT 'Available'
);

-- Create issues table (tracks who has which book)
CREATE TABLE IF NOT EXISTS issues (
    id INT AUTO_INCREMENT PRIMARY KEY,
    book_id INT,
    member_id INT,
    issue_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (book_id) REFERENCES books(id)
);

-- Create returns table
CREATE TABLE IF NOT EXISTS returns (
    id INT AUTO_INCREMENT PRIMARY KEY,
    book_id INT,
    member_id INT,
    return_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (book_id) REFERENCES books(id)
);

-- Insert sample data (optional)
INSERT INTO books (id, title, author, publish_year, status) VALUES
(1, 'Java Programming', 'John Smith', '2020', 'Available'),
(2, 'Database Systems', 'Alice Johnson', '2019', 'Available'),
(3, 'Data Structures', 'Bob Wilson', '2021', 'Available');

-- Grant privileges (optional, for non-root user)
-- GRANT ALL PRIVILEGES ON shelfmate.* TO 'shelfmate_user'@'localhost';
-- FLUSH PRIVILEGES;

SELECT 'Database initialized successfully!' AS message;