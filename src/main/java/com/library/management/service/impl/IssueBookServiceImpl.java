package com.library.management.service.impl;

import com.library.management.dto.request.IssueBookRequest;
import com.library.management.dto.response.IssueBookResponse;
import com.library.management.entity.Book;
import com.library.management.entity.IssueBook;
import com.library.management.entity.Student;
import com.library.management.exception.DuplicateResourceException;
import com.library.management.exception.ResourceNotFoundException;
import com.library.management.repository.BookRepository;
import com.library.management.repository.IssueBookRepository;
import com.library.management.repository.StudentRepository;
import com.library.management.service.IssueBookService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class IssueBookServiceImpl
        implements IssueBookService {

    private final IssueBookRepository issueRepository;

    private final StudentRepository studentRepository;

    private final BookRepository bookRepository;

    @Override
    public IssueBookResponse issueBook(
            IssueBookRequest request) {

        Student student =
                studentRepository.findById(request.getStudentId())
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Student not found"));

        Book book =
                bookRepository.findById(request.getBookId())
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Book not found"));

        if (issueRepository.existsByStudentAndBookAndStatus(
                student,
                book,
                "ISSUED")) {

            throw new DuplicateResourceException(
                    "Book is already issued to this student");
        }

        if (book.getQuantity() <= 0) {

            throw new ResourceNotFoundException(
                    "Book is out of stock");
        }

        book.setQuantity(
                book.getQuantity() - 1);

        bookRepository.save(book);

        IssueBook issueBook =
                IssueBook.builder()
                        .student(student)
                        .book(book)
                        .issueDate(request.getIssueDate())
                        .dueDate(request.getDueDate())
                        .status("ISSUED")
                        .build();

        IssueBook savedIssue =
                issueRepository.save(issueBook);

        return IssueBookResponse.builder()
                .id(savedIssue.getId())
                .studentName(
                        savedIssue.getStudent().getFirstName()
                                + " "
                                + savedIssue.getStudent().getLastName())
                .bookTitle(
                        savedIssue.getBook().getTitle())
                .issueDate(savedIssue.getIssueDate())
                .dueDate(savedIssue.getDueDate())
                .returnDate(savedIssue.getReturnDate())
                .status(savedIssue.getStatus())
                .build();
    }

    @Override
    public List<IssueBookResponse>
    getAllIssuedBooks() {

        return issueRepository.findAll()
                .stream()
                .map(issue ->
                        IssueBookResponse.builder()
                                .id(issue.getId())
                                .studentName(
                                        issue.getStudent().getFirstName()
                                                + " "
                                                + issue.getStudent().getLastName())
                                .bookTitle(
                                        issue.getBook().getTitle())
                                .issueDate(issue.getIssueDate())
                                .dueDate(issue.getDueDate())
                                .returnDate(issue.getReturnDate())
                                .status(issue.getStatus())
                                .build())
                .toList();
    }

    @Override
    public IssueBookResponse returnBook(
            Long id) {

        IssueBook issueBook =
                issueRepository.findById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Issue record not found"));

        if ("RETURNED".equals(issueBook.getStatus())) {

            throw new DuplicateResourceException(
                    "Book already returned");
        }

        issueBook.setReturnDate(
                LocalDate.now());

        issueBook.setStatus(
                "RETURNED");

        Book book =
                issueBook.getBook();

        book.setQuantity(
                book.getQuantity() + 1);

        bookRepository.save(book);

        IssueBook updatedIssue =
                issueRepository.save(issueBook);

        return IssueBookResponse.builder()
                .id(updatedIssue.getId())
                .studentName(
                        updatedIssue.getStudent().getFirstName()
                                + " "
                                + updatedIssue.getStudent().getLastName())
                .bookTitle(
                        updatedIssue.getBook().getTitle())
                .issueDate(updatedIssue.getIssueDate())
                .dueDate(updatedIssue.getDueDate())
                .returnDate(updatedIssue.getReturnDate())
                .status(updatedIssue.getStatus())
                .build();
    }


    @Override
    public IssueBookResponse getIssueBookById(
        Long id) {

    IssueBook issueBook =
            issueRepository.findById(id)
                    .orElseThrow(() ->
                            new ResourceNotFoundException(
                                    "Issue record not found"));

    return IssueBookResponse.builder()
            .id(issueBook.getId())
            .studentName(
                    issueBook.getStudent().getFirstName()
                            + " "
                            + issueBook.getStudent().getLastName())
            .bookTitle(
                    issueBook.getBook().getTitle())
            .issueDate(issueBook.getIssueDate())
            .dueDate(issueBook.getDueDate())
            .returnDate(issueBook.getReturnDate())
            .status(issueBook.getStatus())
            .build();
    }

    @Override
    public void deleteIssueBook(
        Long id) {

    IssueBook issueBook =
            issueRepository.findById(id)
                    .orElseThrow(() ->
                            new ResourceNotFoundException(
                                    "Issue record not found"));

    if ("ISSUED".equals(issueBook.getStatus())) {

        Book book = issueBook.getBook();

        book.setQuantity(
                book.getQuantity() + 1);

        bookRepository.save(book);
    }

    issueRepository.delete(issueBook);
    }
}