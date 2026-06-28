package com.library.management.dto.request;

import lombok.Data;

@Data
public class StudentRequest {

    private String firstName;

    private String lastName;

    private String email;

    private String phoneNumber;

    private String department;

    private Integer year;
}