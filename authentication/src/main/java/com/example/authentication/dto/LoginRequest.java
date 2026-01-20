package com.example.authentication.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class LoginRequest {

    private String username;

    private String password;

    public LoginRequest(String password, String username) {
        this.password = password;
        this.username = username;
    }

    public LoginRequest() {
    }
}
