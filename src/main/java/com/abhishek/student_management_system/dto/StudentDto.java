package com.abhishek.student_management_system.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StudentDto {
    private Long id;

    @NotEmpty(message = "First name should not be empty ")
    private String firstName;

    @NotEmpty(message = "Last name should not be empty ")
    private String lastName;

    @NotEmpty(message = "Email should not be empty ")
    @Email
    private String email;
}
