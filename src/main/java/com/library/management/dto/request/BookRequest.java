package com.library.management.dto.request;

import lombok.Data;

@Data
public class BookRequest {

    private String title;
    private String author;
    private String isbn;
    private String category;
    private Integer quantity;
}