package com.library.management.dto.request;

import lombok.Data;

import java.time.LocalDate;

@Data
public class IssueBookRequest {

    private Long studentId;

    private Long bookId;

    private LocalDate issueDate;

    private LocalDate dueDate;
}