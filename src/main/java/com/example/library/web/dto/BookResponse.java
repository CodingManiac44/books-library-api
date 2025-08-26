package com.example.library.web.dto;

import java.time.Instant;
import java.util.UUID;

public class BookResponse {
    private UUID id;
    private String isbn;
    private String title;
    private String author;
    private boolean available;
    private UUID borrowedBy;
    private Instant borrowedAt;

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }
    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }
    public UUID getBorrowedBy() { return borrowedBy; }
    public void setBorrowedBy(UUID borrowedBy) { this.borrowedBy = borrowedBy; }
    public Instant getBorrowedAt() { return borrowedAt; }
    public void setBorrowedAt(Instant borrowedAt) { this.borrowedAt = borrowedAt; }
}
