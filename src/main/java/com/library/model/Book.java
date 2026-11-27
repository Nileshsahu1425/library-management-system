package com.library.model;

/**
 * Encapsulated Domain Model representing a Library Book
 * Author: Nilesh Sahu
 */
public class Book {
    private String id;
    private String title;
    private String author;
    private String category;
    private int copies;
    private int available;

    public Book() {}

    public Book(String id, String title, String author, String category, int copies, int available) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.category = category;
        this.copies = copies;
        this.available = available;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public int getCopies() { return copies; }
    public void setCopies(int copies) { this.copies = copies; }

    public int getAvailable() { return available; }
    public void setAvailable(int available) { this.available = available; }
}
