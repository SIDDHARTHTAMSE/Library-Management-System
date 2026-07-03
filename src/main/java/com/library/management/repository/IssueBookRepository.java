package com.library.management.repository;

import com.library.management.entity.Book;
import com.library.management.entity.IssueBook;
import com.library.management.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IssueBookRepository
        extends JpaRepository<IssueBook, Long> {

    boolean existsByStudentAndBookAndStatus(
            Student student,
            Book book,
            String status
    );
}