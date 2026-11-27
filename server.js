/**
 * Library Management System - REST API Server
 * Production Deployment Server for Render
 * Author: Nilesh Sahu
 */

const express = require('express');
const path = require('path');
const crypto = require('crypto');

const app = express();
const PORT = process.env.PORT || 3000;

app.use(express.json());
app.use(express.static(path.join(__dirname, 'public')));

// In-memory persistent database store initialized with sample seed data
let database = {
  books: [
    { id: "b1", title: "Database Management Systems", author: "Raghu Ramakrishnan", category: "Computer Science", copies: 5, available: 5 },
    { id: "b2", title: "A Brief History of Time", author: "Stephen Hawking", category: "Science", copies: 3, available: 3 },
    { id: "b3", title: "Discrete Mathematics", author: "Kenneth Rosen", category: "Mathematics", copies: 4, available: 4 },
    { id: "b4", title: "To Kill a Mockingbird", author: "Harper Lee", category: "Literature", copies: 2, available: 2 },
    { id: "b5", title: "Sapiens: A Brief History of Humankind", author: "Yuval Noah Harari", category: "History", copies: 4, available: 4 }
  ],
  members: [
    { id: "MEM-001", name: "Nilesh Sahu", department: "AI & Data Science" },
    { id: "MEM-002", name: "Aarav Sharma", department: "Computer Science" },
    { id: "MEM-003", name: "Priya Patel", department: "Information Technology" }
  ],
  issues: [
    {
      id: "iss-1",
      bookId: "b1",
      memberId: "MEM-001",
      dueDate: "2026-12-05",
      returned: false
    }
  ]
};

// GET full library snapshot
app.get('/api/library', (req, res) => {
  res.json(database);
});

// POST register new book
app.post('/api/books', (req, res) => {
  const { title, author, category, copies } = req.body;
  if (!title || !author) {
    return res.status(400).json({ message: "Title and author are required." });
  }
  const book = {
    id: crypto.randomUUID(),
    title,
    author,
    category: category || "General",
    copies: Number(copies) || 1,
    available: Number(copies) || 1
  };
  database.books.push(book);
  res.status(201).json(book);
});

// DELETE remove book
app.delete('/api/books/:id', (req, res) => {
  const { id } = req.params;
  database.books = database.books.filter(b => b.id !== id);
  res.status(204).end();
});

// POST register new member
app.post('/api/members', (req, res) => {
  const { id, name, department } = req.body;
  if (!id || !name) {
    return res.status(400).json({ message: "Member ID and Name are required." });
  }
  const member = { id, name, department: department || "General" };
  database.members.push(member);
  res.status(201).json(member);
});

// PATCH edit member details
app.patch('/api/members/:id', (req, res) => {
  const { id } = req.params;
  const { name, department } = req.body;
  const member = database.members.find(m => m.id === id);
  if (!member) {
    return res.status(404).json({ message: "Member not found." });
  }
  if (name) member.name = name;
  if (department) member.department = department;
  res.json(member);
});

// POST issue book
app.post('/api/issues', (req, res) => {
  const { bookId, memberId, dueDate } = req.body;
  const book = database.books.find(b => b.id === bookId);
  if (!book || book.available <= 0) {
    return res.status(400).json({ message: "Book is currently unavailable." });
  }
  book.available -= 1;
  const issue = {
    id: crypto.randomUUID(),
    bookId,
    memberId,
    dueDate,
    returned: false
  };
  database.issues.push(issue);
  res.status(201).json(issue);
});

// PATCH return / deposit book
app.patch('/api/issues/:id/return', (req, res) => {
  const { id } = req.params;
  const issue = database.issues.find(i => i.id === id);
  if (!issue) {
    return res.status(404).json({ message: "Issue record not found." });
  }
  if (!issue.returned) {
    issue.returned = true;
    const book = database.books.find(b => b.id === issue.bookId);
    if (book) book.available += 1;
  }
  res.json(issue);
});

app.listen(PORT, () => {
  console.log(`Central Library Desk active on http://localhost:${PORT}`);
});
