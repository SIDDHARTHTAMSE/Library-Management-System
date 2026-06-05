package com.library.management.mapper;

import com.library.management.dto.request.BookRequest;
import com.library.management.dto.response.BookResponse;
import com.library.management.entity.Book;

public class BookMapper {

    public static Book toEntity(BookRequest request) {

        return Book.builder()
                .title(request.getTitle())
                .author(request.getAuthor())
                .isbn(request.getIsbn())
                .category(request.getCategory())
                .quantity(request.getQuantity())
                .build();
    }

    public static BookResponse toResponse(Book book) {

        return BookResponse.builder()
                .id(book.getId())
                .title(book.getTitle())
                .author(book.getAuthor())
                .isbn(book.getIsbn())
                .category(book.getCategory())
                .quantity(book.getQuantity())
                .build();
    }
}