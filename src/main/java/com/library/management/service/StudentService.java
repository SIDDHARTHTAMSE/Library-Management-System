package com.library.management.service;

import com.library.management.dto.request.StudentRequest;
import com.library.management.dto.response.StudentResponse;

import java.util.List;

public interface StudentService {

    StudentResponse createStudent(
            StudentRequest request);

    List<StudentResponse> getAllStudents();

    StudentResponse getStudentById(Long id);

    StudentResponse updateStudent(
            Long id,
            StudentRequest request);

    void deleteStudent(Long id);
}