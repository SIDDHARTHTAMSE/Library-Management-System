package com.library.management.service.impl;

import com.library.management.dto.request.BookRequest;
import com.library.management.dto.response.BookResponse;
import com.library.management.entity.Book;
import com.library.management.repository.BookRepository;
import com.library.management.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {

    private final BookRepository repository;

    @Override
    public BookResponse createBook(BookRequest request) {

        Book book = Book.builder()
                .title(request.getTitle())
                .author(request.getAuthor())
                .isbn(request.getIsbn())
                .category(request.getCategory())
                .quantity(request.getQuantity())
                .build();

        Book savedBook = repository.save(book);

        return BookResponse.builder()
                .id(savedBook.getId())
                .title(savedBook.getTitle())
                .author(savedBook.getAuthor())
                .isbn(savedBook.getIsbn())
                .category(savedBook.getCategory())
                .quantity(savedBook.getQuantity())
                .build();
    }

    @Override
    public List<BookResponse> getAllBooks() {

        return repository.findAll()
                .stream()
                .map(book -> BookResponse.builder()
                        .id(book.getId())
                        .title(book.getTitle())
                        .author(book.getAuthor())
                        .isbn(book.getIsbn())
                        .category(book.getCategory())
                        .quantity(book.getQuantity())
                        .build())
                .toList();
    }

    @Override
    public BookResponse getBookById(Long id) {

        Book book = repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Book not found"));

        return BookResponse.builder()
                .id(book.getId())
                .title(book.getTitle())
                .author(book.getAuthor())
                .isbn(book.getIsbn())
                .category(book.getCategory())
                .quantity(book.getQuantity())
                .build();
    }

    @Override
    public BookResponse updateBook(Long id, BookRequest request) {

        Book book = repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Book not found"));

        book.setTitle(request.getTitle());
        book.setAuthor(request.getAuthor());
        book.setIsbn(request.getIsbn());
        book.setCategory(request.getCategory());
        book.setQuantity(request.getQuantity());

        Book updatedBook = repository.save(book);

        return BookResponse.builder()
                .id(updatedBook.getId())
                .title(updatedBook.getTitle())
                .author(updatedBook.getAuthor())
                .isbn(updatedBook.getIsbn())
                .category(updatedBook.getCategory())
                .quantity(updatedBook.getQuantity())
                .build();
    }

    @Override
    public void deleteBook(Long id) {

        repository.deleteById(id);
    }
}