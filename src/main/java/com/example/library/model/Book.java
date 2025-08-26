package com.example.library.model;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "books", indexes = {
        @Index(name = "idx_books_isbn", columnList = "isbn")
})
public class Book {

    @Id
    @GeneratedValue
    private UUID id;

    @Column(nullable = false)
    private String isbn;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String author;

    // Borrowing state: null if not borrowed
    private UUID borrowedBy; // Borrower id
    private Instant borrowedAt;

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public UUID getBorrowedBy() { return borrowedBy; }
    public void setBorrowedBy(UUID borrowedBy) { this.borrowedBy = borrowedBy; }

    public Instant getBorrowedAt() { return borrowedAt; }
    public void setBorrowedAt(Instant borrowedAt) { this.borrowedAt = borrowedAt; }

    @Transient
    public boolean isAvailable() {
        return borrowedBy == null;
    }
}
