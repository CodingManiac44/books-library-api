package com.example.library.service;

import com.example.library.model.Book;
import com.example.library.model.Borrower;
import com.example.library.repo.BookRepository;
import com.example.library.repo.BorrowerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
public class LibraryService {

    private final BorrowerRepository borrowerRepository;
    private final BookRepository bookRepository;

    public LibraryService(BorrowerRepository borrowerRepository, BookRepository bookRepository) {
        this.borrowerRepository = borrowerRepository;
        this.bookRepository = bookRepository;
    }

    public Borrower createBorrower(Borrower b) {
        return borrowerRepository.save(b);
    }

    public Book createBook(Book b) {
        return bookRepository.save(b);
    }

    public List<Book> listBooks() {
        return bookRepository.findAll();
    }

    @Transactional
    public Book borrowBook(UUID borrowerId, UUID bookId) {
        Borrower borrower = borrowerRepository.findById(borrowerId)
                .orElseThrow(() -> new com.example.library.service.NotFoundException("Borrower not found"));
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new com.example.library.service.NotFoundException("Book not found"));

        if (!book.isAvailable()) {
            throw new com.example.library.service.ConflictException("Book is already borrowed");
        }
        book.setBorrowedBy(borrower.getId());
        book.setBorrowedAt(Instant.now());
        return book;
    }

    @Transactional
    public Book returnBook(UUID borrowerId, UUID bookId) {
        Borrower borrower = borrowerRepository.findById(borrowerId)
                .orElseThrow(() -> new com.example.library.service.NotFoundException("Borrower not found"));
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new com.example.library.service.NotFoundException("Book not found"));

        if (book.isAvailable()) {
            throw new com.example.library.service.ConflictException("Book is not borrowed");
        }
        if (!borrower.getId().equals(book.getBorrowedBy())) {
            throw new com.example.library.service.ForbiddenException("This borrower did not borrow the book");
        }
        book.setBorrowedBy(null);
        book.setBorrowedAt(null);
        return book;
    }
}
