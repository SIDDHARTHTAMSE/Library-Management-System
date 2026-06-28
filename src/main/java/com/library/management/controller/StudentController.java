package com.library.management.controller;

import com.library.management.dto.request.StudentRequest;
import com.library.management.dto.response.StudentResponse;
import com.library.management.service.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/students")
@RequiredArgsConstructor
@Tag(
        name = "Student Management",
        description = "APIs for managing students"
)
public class StudentController {

    private final StudentService service;

    @PostMapping
    @Operation(summary = "Create Student")
    public StudentResponse createStudent(
            @RequestBody StudentRequest request) {

        return service.createStudent(request);
    }

    @GetMapping
    @Operation(summary = "Get All Students")
    public List<StudentResponse>
    getAllStudents() {

        return service.getAllStudents();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get Student By Id")
    public StudentResponse getStudentById(
            @PathVariable Long id) {

        return service.getStudentById(id);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update Student")
    public StudentResponse updateStudent(
            @PathVariable Long id,
            @RequestBody StudentRequest request) {

        return service.updateStudent(
                id,
                request);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete Student")
    public String deleteStudent(
            @PathVariable Long id) {

        service.deleteStudent(id);

        return "Student deleted successfully";
    }
}