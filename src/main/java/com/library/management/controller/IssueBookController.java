package com.library.management.controller;

import com.library.management.dto.request.IssueBookRequest;
import com.library.management.dto.response.IssueBookResponse;
import com.library.management.service.IssueBookService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/issues")
@RequiredArgsConstructor
@Tag(
        name = "Issue Book Management",
        description = "APIs for issuing and returning books"
)
public class IssueBookController {

    private final IssueBookService service;

    @PostMapping
    @Operation(
            summary = "Issue Book",
            description = "Issues a book to a student"
    )
    public IssueBookResponse issueBook(
            @RequestBody IssueBookRequest request) {

        return service.issueBook(request);
    }

    @GetMapping
    @Operation(
            summary = "Get All Issued Books",
            description = "Fetches all issued books"
    )
    public List<IssueBookResponse> getAllIssuedBooks() {

        return service.getAllIssuedBooks();
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Get Issue Book By ID",
            description = "Fetches an issued book using its ID"
    )
    public IssueBookResponse getIssueBookById(
            @PathVariable Long id) {

        return service.getIssueBookById(id);
    }

    @PutMapping("/return/{id}")
    @Operation(
            summary = "Return Book",
            description = "Returns an issued book"
    )
    public IssueBookResponse returnBook(
            @PathVariable Long id) {

        return service.returnBook(id);
    }

    @DeleteMapping("/{id}")
    @Operation(
            summary = "Delete Issue Book",
            description = "Deletes an issue record using its ID"
    )
    public String deleteIssueBook(
            @PathVariable Long id) {

        service.deleteIssueBook(id);

        return "Issue record deleted successfully";
    }
}