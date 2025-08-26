package com.example.library.web;

import com.example.library.model.Book;
import com.example.library.web.dto.BookResponse;

public class Mappers {
    public static BookResponse toBookResponse(Book b) {
        BookResponse r = new BookResponse();
        r.setId(b.getId());
        r.setIsbn(b.getIsbn());
        r.setTitle(b.getTitle());
        r.setAuthor(b.getAuthor());
        r.setAvailable(b.isAvailable());
        r.setBorrowedBy(b.getBorrowedBy());
        r.setBorrowedAt(b.getBorrowedAt());
        return r;
    }
}
