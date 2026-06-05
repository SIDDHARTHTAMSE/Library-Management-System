package com.library.management.controller;

import com.library.management.dto.request.BookRequest;
import com.library.management.dto.response.BookResponse;
import com.library.management.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/books")
@RequiredArgsConstructor
public class BookController {

    private final BookService service;

    @PostMapping
    public BookResponse createBook(
            @RequestBody BookRequest request) {

        return service.createBook(request);
    }

    @GetMapping
    public List<BookResponse> getAllBooks() {
        return service.getAllBooks();
    }

    @GetMapping("/{id}")
    public BookResponse getBookById(
            @PathVariable Long id) {

        return service.getBookById(id);
    }

    @PutMapping("/{id}")
    public BookResponse updateBook(
            @PathVariable Long id,
            @RequestBody BookRequest request) {

        return service.updateBook(id, request);
    }

    @DeleteMapping("/{id}")
    public String deleteBook(
            @PathVariable Long id) {

        service.deleteBook(id);

        return "Book deleted successfully";
    }
}