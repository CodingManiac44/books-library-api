package com.example.library.web;

import com.example.library.model.Book;
import com.example.library.service.LibraryService;
import com.example.library.web.dto.BookResponse;
import com.example.library.web.dto.CreateBookRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

import static com.example.library.web.Mappers.toBookResponse;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final LibraryService service;

    public BookController(LibraryService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BookResponse createBook(@Valid @RequestBody CreateBookRequest req) {
        Book b = new Book();
        b.setIsbn(req.getIsbn());
        b.setTitle(req.getTitle());
        b.setAuthor(req.getAuthor());
        return toBookResponse(service.createBook(b));
    }

    @GetMapping
    public List<BookResponse> all() {
        return service.listBooks().stream().map(Mappers::toBookResponse).toList();
    }

    @PostMapping("/borrow/{borrowerId}/{bookId}")
    public BookResponse borrow(@PathVariable UUID borrowerId, @PathVariable UUID bookId) {
        return toBookResponse(service.borrowBook(borrowerId, bookId));
    }

    @PostMapping("/return/{borrowerId}/{bookId}")
    public BookResponse returnBook(@PathVariable UUID borrowerId, @PathVariable UUID bookId) {
        return toBookResponse(service.returnBook(borrowerId, bookId));
    }
}
