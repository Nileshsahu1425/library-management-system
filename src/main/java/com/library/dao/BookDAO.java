package com.library.dao;

import com.library.model.Book;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object executing secure parameterized CRUD operations for Books
 * Author: Nilesh Sahu
 */
public class BookDAO {

    public List<Book> getAllBooks() throws SQLException {
        List<Book> list = new ArrayList<>();
        String query = "SELECT id, title, author, category, copies, available FROM books ORDER BY title ASC";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Book(
                    rs.getString("id"),
                    rs.getString("title"),
                    rs.getString("author"),
                    rs.getString("category"),
                    rs.getInt("copies"),
                    rs.getInt("available")
                ));
            }
        }
        return list;
    }

    public boolean addBook(Book book) throws SQLException {
        String query = "INSERT INTO books (id, title, author, category, copies, available) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, book.getId());
            ps.setString(2, book.getTitle());
            ps.setString(3, book.getAuthor());
            ps.setString(4, book.getCategory());
            ps.setInt(5, book.getCopies());
            ps.setInt(6, book.getAvailable());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean decrementAvailable(String bookId) throws SQLException {
        String query = "UPDATE books SET available = available - 1 WHERE id = ? AND available > 0";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, bookId);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean incrementAvailable(String bookId) throws SQLException {
        String query = "UPDATE books SET available = available + 1 WHERE id = ? AND available < copies";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, bookId);
            return ps.executeUpdate() > 0;
        }
    }
}
