package com.example.library.web;

import com.example.library.model.Borrower;
import com.example.library.service.LibraryService;
import com.example.library.web.dto.CreateBorrowerRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/borrowers")
public class BorrowerController {

    private final LibraryService service;

    public BorrowerController(LibraryService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Borrower createBorrower(@Valid @RequestBody CreateBorrowerRequest req) {
        Borrower b = new Borrower();
        b.setName(req.getName());
        b.setEmail(req.getEmail());
        return service.createBorrower(b);
    }
}
