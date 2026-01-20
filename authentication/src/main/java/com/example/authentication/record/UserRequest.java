package com.example.authentication.record;

public record UserRequest(
        String username,
        String email,
        String password
) {
}
