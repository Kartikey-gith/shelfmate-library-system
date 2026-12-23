import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BookServiceImpl implements BookServiceInterface {

    @Override
    public void addBook(Connection conn, Book book) throws SQLException {
        String sql = "INSERT INTO books (id, title, author, publish_year, status) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, book.getId());
            pstmt.setString(2, book.getTitle());
            pstmt.setString(3, book.getAuthor());
            pstmt.setString(4, book.getPublishYear());
            pstmt.setString(5, book.getStatus());
            pstmt.executeUpdate();
            System.out.println("Book added successfully! ID: " + book.getId());
        }
    }

    @Override
    public void showAllBooks(Connection conn) throws SQLException {
        String sql = "SELECT * FROM books";
        try (PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            boolean hasBooks = false;
            while (rs.next()) {
                hasBooks = true;
                Book book = new Book(
                    rs.getInt("id"),
                    rs.getString("title"),
                    rs.getString("author"),
                    rs.getString("publish_year"),
                    rs.getString("status")
                );
                System.out.println(book);
            }
            if (!hasBooks) {
                System.out.println("No books found in the database.");
            }
        }
    }

    @Override
    public void showAvailableBooks(Connection conn) throws SQLException {
        String sql = "SELECT * FROM books WHERE status = 'Available'";
        try (PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            boolean hasBooks = false;
            while (rs.next()) {
                hasBooks = true;
                Book book = new Book(
                    rs.getInt("id"),
                    rs.getString("title"),
                    rs.getString("author"),
                    rs.getString("publish_year"),
                    rs.getString("status")
                );
                System.out.println(book);
            }
            if (!hasBooks) {
                System.out.println("No available books.");
            }
        }
    }

    @Override
    public boolean issueBook(Connection conn, int bookId, int memberId) throws SQLException {
        // First check if book exists and is available
        String checkSql = "SELECT status FROM books WHERE id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(checkSql)) {
            pstmt.setInt(1, bookId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (!rs.next()) {
                    System.out.println("Book with ID " + bookId + " does not exist.");
                    return false;
                }
                String status = rs.getString("status");
                if (!"Available".equals(status)) {
                    System.out.println("Book with ID " + bookId + " is already issued (status: " + status + ").");
                    return false; // Book already issued
                }
            }
        }

        // Issue the book - mark as issued
        String updateSql = "UPDATE books SET status = 'Issued' WHERE id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(updateSql)) {
            pstmt.setInt(1, bookId);
            int rowsUpdated = pstmt.executeUpdate();
            if (rowsUpdated > 0) {
                System.out.println("Book ID " + bookId + " successfully issued to member " + memberId + ".");

                // Record the issue transaction
                String issueSql = "INSERT INTO issues (book_id, member_id, issue_date) VALUES (?, ?, NOW())";
                try (PreparedStatement issueStmt = conn.prepareStatement(issueSql)) {
                    issueStmt.setInt(1, bookId);
                    issueStmt.setInt(2, memberId);
                    issueStmt.executeUpdate();
                }
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean returnBook(Connection conn, int bookId) throws SQLException {
        // First check if book is currently issued
        String checkSql = "SELECT status FROM books WHERE id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(checkSql)) {
            pstmt.setInt(1, bookId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (!rs.next()) {
                    System.out.println("Book with ID " + bookId + " does not exist.");
                    return false;
                }
                String status = rs.getString("status");
                if ("Available".equals(status)) {
                    System.out.println("Book with ID " + bookId + " is already available.");
                    return false;
                }
            }
        }

        // Return the book - mark as available
        String updateSql = "UPDATE books SET status = 'Available' WHERE id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(updateSql)) {
            pstmt.setInt(1, bookId);
            int rowsUpdated = pstmt.executeUpdate();
            if (rowsUpdated > 0) {
                System.out.println("Book ID " + bookId + " successfully returned.");

                // Record the return transaction
                String returnSql = "INSERT INTO returns (book_id, member_id, return_date) VALUES (?, ?, NOW())";
                try (PreparedStatement returnStmt = conn.prepareStatement(returnSql)) {
                    returnStmt.setInt(1, bookId);
                    // We don't have memberId easily here, could query issues table first
                    returnStmt.setNull(2, java.sql.Types.INTEGER);
                    returnStmt.executeUpdate();
                }
                return true;
            }
        }
        return false;
    }
}