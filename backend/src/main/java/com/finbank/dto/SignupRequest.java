package com.finbank.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record SignupRequest(
        @JsonAlias({"fullName", "username"})
        @NotBlank(message = "Name is required")
        String name,

        @NotBlank(message = "Email is required")
        @JsonAlias({"emailAddress", "userEmail"})
        @Email(message = "Invalid email")
        String email,

        @NotBlank(message = "Password is required")
        @Size(min = 8, message = "Password must contain at least 8 characters")
        String password
) {
    public SignupRequest {
        email = email == null ? null : email.trim();
    }
}
