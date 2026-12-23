import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Main {
    private static final String URL = "jdbc:mysql://localhost:3306/shelfmate";
    private static final String USER = "root";
    private static final String PASSWORD = "7887";
    private static BookServiceInterface bookService;
    private static Scanner sc;
    private static Connection conn;

    public static void main(String[] args) {
        try {
            // Load MySQL JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("MySQL JDBC Driver loaded successfully.");
        } catch (ClassNotFoundException e) {
            System.err.println("MySQL JDBC Driver not found. Please add it to the classpath.");
            e.printStackTrace();
            return;
        }

        try {
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Connected to MySQL database 'shelfmate' successfully!");
            bookService = new BookServiceImpl();
            sc = new Scanner(System.in);

            // Initialize database tables
            initializeDatabase(conn);

            do {
                displayMenu();
                int ch = sc.nextInt();

                switch (ch) {
                    case 1:
                        addBook();
                        break;
                    case 2:
                        bookService.showAllBooks(conn);
                        break;
                    case 3:
                        bookService.showAvailableBooks(conn);
                        break;
                    case 4:
                        issueBook();
                        break;
                    case 5:
                        returnBook();
                        break;
                    case 6:
                        System.out.println("Exiting ShelfMate. Goodbye!");
                        return;
                    default:
                        System.out.println("Invalid choice! Please enter 1-6.");
                }
            } while (true);

        } catch (SQLException e) {
            System.err.println("Database connection error:");
            e.printStackTrace();
            return;
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
            if (sc != null) {
                sc.close();
            }
        }
    }

    private static void initializeDatabase(Connection conn) throws SQLException {
        // Create books table
        String createBooksTable = """
            CREATE TABLE IF NOT EXISTS books (
                id INT PRIMARY KEY,
                title VARCHAR(255) NOT NULL,
                author VARCHAR(255) NOT NULL,
                publish_year VARCHAR(4),
                status VARCHAR(20) DEFAULT 'Available'
            )
        """;
        try (var stmt = conn.createStatement()) {
            stmt.execute(createBooksTable);
        }

        // Create issues table (tracks who has which book)
        String createIssuesTable = """
            CREATE TABLE IF NOT EXISTS issues (
                id INT AUTO_INCREMENT PRIMARY KEY,
                book_id INT,
                member_id INT,
                issue_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                FOREIGN KEY (book_id) REFERENCES books(id)
            )
        """;
        try (var stmt = conn.createStatement()) {
            stmt.execute(createIssuesTable);
        }

        // Create returns table
        String createReturnsTable = """
            CREATE TABLE IF NOT EXISTS returns (
                id INT AUTO_INCREMENT PRIMARY KEY,
                book_id INT,
                member_id INT,
                return_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                FOREIGN KEY (book_id) REFERENCES books(id)
            )
        """;
        try (var stmt = conn.createStatement()) {
            stmt.execute(createReturnsTable);
        }

        System.out.println("Database tables initialized.");
    }

    private static void addBook() {
        System.out.print("Enter book ID: ");
        int id = sc.nextInt();
        sc.nextLine(); // consume newline
        System.out.print("Enter book title: ");
        String title = sc.nextLine();
        System.out.print("Enter book author: ");
        String author = sc.nextLine();
        System.out.print("Enter publish year: ");
        String year = sc.nextLine();

        Book book = new Book(id, title, author, year, "Available");
        try {
            bookService.addBook(conn, book);
        } catch (SQLException e) {
            System.err.println("Error adding book: " + e.getMessage());
            // Check if book already exists
            if (e.getErrorCode() == 1062) { // Duplicate entry
                System.out.println("A book with ID " + id + " already exists!");
            }
        }
    }

    private static void issueBook() {
        System.out.print("Enter book ID to issue: ");
        int bookId = sc.nextInt();
        System.out.print("Enter member ID: ");
        int memberId = sc.nextInt();

        try {
            boolean success = bookService.issueBook(conn, bookId, memberId);
            if (success) {
                System.out.println("Book issued successfully!");
            }
        } catch (SQLException e) {
            System.err.println("Error issuing book: " + e.getMessage());
        }
    }

    private static void returnBook() {
        System.out.print("Enter book ID to return: ");
        int bookId = sc.nextInt();

        try {
            boolean success = bookService.returnBook(conn, bookId);
            if (success) {
                System.out.println("Book returned successfully!");
            }
        } catch (SQLException e) {
            System.err.println("Error returning book: " + e.getMessage());
        }
    }

    private static void displayMenu() {
        System.out.println("\n=== ShelfMate: Library Management System ===");
        System.out.println("1. Add Book");
        System.out.println("2. Show All Books");
        System.out.println("3. Show Available Books");
        System.out.println("4. Issue Book");
        System.out.println("5. Return Book");
        System.out.println("6. Exit");
        System.out.print("Enter your choice: ");
    }
}