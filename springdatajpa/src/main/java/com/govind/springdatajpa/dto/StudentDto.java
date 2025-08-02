package com.govind.springdatajpa.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;

public record StudentDto(
        @NotEmpty(message = "First name should not be empty")
        String firstName,
        @NotEmpty(message = "Last name should not be empty")
        String lastName,
        @Email
        String email,
        int age,
        int schoolId
) {
}
