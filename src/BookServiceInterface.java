import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public interface BookServiceInterface {
    void addBook(Connection conn, Book book) throws SQLException;
    void showAllBooks(Connection conn) throws SQLException;
    void showAvailableBooks(Connection conn) throws SQLException;
    boolean issueBook(Connection conn, int bookId, int memberId) throws SQLException;
    boolean returnBook(Connection conn, int bookId) throws SQLException;
}