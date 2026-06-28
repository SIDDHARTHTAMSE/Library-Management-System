package com.library.management.service.impl;

import com.library.management.dto.request.StudentRequest;
import com.library.management.dto.response.StudentResponse;
import com.library.management.entity.Student;
import com.library.management.repository.StudentRepository;
import com.library.management.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl
        implements StudentService {

    private final StudentRepository repository;

    @Override
    public StudentResponse createStudent(
            StudentRequest request) {

        Student student = Student.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .phoneNumber(request.getPhoneNumber())
                .department(request.getDepartment())
                .year(request.getYear())
                .build();

        Student savedStudent =
                repository.save(student);

        return StudentResponse.builder()
                .id(savedStudent.getId())
                .firstName(savedStudent.getFirstName())
                .lastName(savedStudent.getLastName())
                .email(savedStudent.getEmail())
                .phoneNumber(savedStudent.getPhoneNumber())
                .department(savedStudent.getDepartment())
                .year(savedStudent.getYear())
                .build();
    }

    @Override
    public List<StudentResponse>
    getAllStudents() {

        return repository.findAll()
                .stream()
                .map(student ->
                        StudentResponse.builder()
                                .id(student.getId())
                                .firstName(student.getFirstName())
                                .lastName(student.getLastName())
                                .email(student.getEmail())
                                .phoneNumber(student.getPhoneNumber())
                                .department(student.getDepartment())
                                .year(student.getYear())
                                .build())
                .toList();
    }

    @Override
    public StudentResponse getStudentById(
            Long id) {

        Student student =
                repository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Student not found"));

        return StudentResponse.builder()
                .id(student.getId())
                .firstName(student.getFirstName())
                .lastName(student.getLastName())
                .email(student.getEmail())
                .phoneNumber(student.getPhoneNumber())
                .department(student.getDepartment())
                .year(student.getYear())
                .build();
    }

    @Override
    public StudentResponse updateStudent(
            Long id,
            StudentRequest request) {

        Student student =
                repository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Student not found"));

        student.setFirstName(
                request.getFirstName());

        student.setLastName(
                request.getLastName());

        student.setEmail(
                request.getEmail());

        student.setPhoneNumber(
                request.getPhoneNumber());

        student.setDepartment(
                request.getDepartment());

        student.setYear(
                request.getYear());

        Student updatedStudent =
                repository.save(student);

        return StudentResponse.builder()
                .id(updatedStudent.getId())
                .firstName(updatedStudent.getFirstName())
                .lastName(updatedStudent.getLastName())
                .email(updatedStudent.getEmail())
                .phoneNumber(updatedStudent.getPhoneNumber())
                .department(updatedStudent.getDepartment())
                .year(updatedStudent.getYear())
                .build();
    }

    @Override
    public void deleteStudent(Long id) {

        repository.deleteById(id);
    }
}