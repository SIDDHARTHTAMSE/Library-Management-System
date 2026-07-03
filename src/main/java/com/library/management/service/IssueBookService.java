package com.library.management.service;

import com.library.management.dto.request.IssueBookRequest;
import com.library.management.dto.response.IssueBookResponse;

import java.util.List;

public interface IssueBookService {

    IssueBookResponse issueBook(IssueBookRequest request);

    List<IssueBookResponse> getAllIssuedBooks();

    IssueBookResponse getIssueBookById(Long id);

    IssueBookResponse returnBook(Long id);

    void deleteIssueBook(Long id);
}