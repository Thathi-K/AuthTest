package com.example.authentication.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record UserRequestDto(
        @NotBlank(message = "Username must contain between 2 and 30 characters")
        String username,

        @Email(message = "Email must be of the format name@gmail.com")
        @NotBlank(message = "Email must contain an email")
        String email,

        @NotBlank(message="Password cannot be blank")
        String password
) {
}
