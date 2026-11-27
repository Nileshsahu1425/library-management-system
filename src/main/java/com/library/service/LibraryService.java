package com.library.service;

import com.library.dao.BookDAO;
import com.library.model.Book;
import java.sql.SQLException;
import java.util.List;
import java.util.UUID;

/**
 * Service Layer enforcing core business logic and invariants
 * Author: Nilesh Sahu
 */
public class LibraryService {
    private final BookDAO bookDAO = new BookDAO();

    public List<Book> listCatalog() throws SQLException {
        return bookDAO.getAllBooks();
    }

    public Book registerNewBook(String title, String author, String category, int copies) throws SQLException {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Book title cannot be empty");
        }
        String id = UUID.randomUUID().toString();
        Book book = new Book(id, title.trim(), author.trim(), category, copies, copies);
        bookDAO.addBook(book);
        return book;
    }
}
