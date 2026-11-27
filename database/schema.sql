-- ==========================================================
-- Library Management System Database Schema (MySQL)
-- Author: Nilesh Sahu
-- ==========================================================

CREATE DATABASE IF NOT EXISTS library_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE library_db;

-- 1. Books Catalog Table
CREATE TABLE IF NOT EXISTS books (
    id VARCHAR(64) PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    author VARCHAR(255) NOT NULL,
    category VARCHAR(100) NOT NULL,
    copies INT NOT NULL DEFAULT 1,
    available INT NOT NULL DEFAULT 1,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_category (category),
    INDEX idx_title (title)
);

-- 2. Members / Students Directory Table
CREATE TABLE IF NOT EXISTS members (
    id VARCHAR(64) PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    department VARCHAR(100) NOT NULL,
    registered_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_name (name)
);

-- 3. Book Issue / Return Tracking Table
CREATE TABLE IF NOT EXISTS issue_records (
    id VARCHAR(64) PRIMARY KEY,
    book_id VARCHAR(64) NOT NULL,
    member_id VARCHAR(64) NOT NULL,
    issue_date DATE NOT NULL,
    due_date DATE NOT NULL,
    return_date DATE NULL,
    returned BOOLEAN NOT NULL DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (book_id) REFERENCES books(id) ON DELETE CASCADE,
    FOREIGN KEY (member_id) REFERENCES members(id) ON DELETE CASCADE,
    INDEX idx_due_date (due_date),
    INDEX idx_returned (returned)
);

-- Seed Initial Books
INSERT INTO books (id, title, author, category, copies, available) VALUES
('b1', 'Database Management Systems', 'Raghu Ramakrishnan', 'Computer Science', 5, 5),
('b2', 'Introduction to Algorithms (CLRS)', 'Thomas H. Cormen', 'Computer Science', 4, 4),
('b3', 'A Brief History of Time', 'Stephen Hawking', 'Science', 3, 3),
('b4', 'Discrete Mathematics and Its Applications', 'Kenneth Rosen', 'Mathematics', 4, 4),
('b5', 'Clean Code: A Handbook of Agile Software Craftsmanship', 'Robert C. Martin', 'Computer Science', 6, 6)
ON DUPLICATE KEY UPDATE title=VALUES(title);

-- Seed Initial Members
INSERT INTO members (id, name, department) VALUES
('MEM-101', 'Nilesh Sahu', 'Artificial Intelligence & Data Science'),
('MEM-102', 'Aarav Sharma', 'Computer Science & Engineering'),
('MEM-103', 'Priya Patel', 'Information Technology')
ON DUPLICATE KEY UPDATE name=VALUES(name);
