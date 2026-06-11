package com.library.management.controller;

import com.library.management.dto.request.BookRequest;
import com.library.management.dto.response.BookResponse;
import com.library.management.service.BookService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/books")
@RequiredArgsConstructor
@Tag(
        name = "Book Management",
        description = "APIs for managing books in the library"
)
public class BookController {

    private final BookService service;

    @PostMapping
    @Operation(
            summary = "Create Book",
            description = "Creates a new book in the library"
    )
    public BookResponse createBook(
            @RequestBody BookRequest request) {

        return service.createBook(request);
    }

    @GetMapping
    @Operation(
            summary = "Get All Books",
            description = "Fetches all books available in the library"
    )
    public List<BookResponse> getAllBooks() {

        return service.getAllBooks();
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Get Book By ID",
            description = "Fetches a book using its unique ID"
    )
    public BookResponse getBookById(
            @PathVariable Long id) {

        return service.getBookById(id);
    }

    @PutMapping("/{id}")
    @Operation(
            summary = "Update Book",
            description = "Updates the details of an existing book"
    )
    public BookResponse updateBook(
            @PathVariable Long id,
            @RequestBody BookRequest request) {

        return service.updateBook(id, request);
    }

    @DeleteMapping("/{id}")
    @Operation(
            summary = "Delete Book",
            description = "Deletes a book from the library using its ID"
    )
    public String deleteBook(
            @PathVariable Long id) {

        service.deleteBook(id);

        return "Book deleted successfully";
    }
}