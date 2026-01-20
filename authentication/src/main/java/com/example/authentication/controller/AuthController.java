package com.example.authentication.controller;

import com.example.authentication.dto.AuthResponse;
import com.example.authentication.dto.LoginRequest;
import com.example.authentication.service.AuthenticationService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path="/auth")
public class AuthController {

    private final AuthenticationService authenticationService;


    public AuthController(AuthenticationService authenticationService) {
        this.authenticationService = authenticationService;
    }

    @PostMapping
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest loginRequest){

       UserDetails userDetails= authenticationService.authenticate(
                loginRequest.getUsername(),
                loginRequest.getPassword()
        );

       String tokenValue=authenticationService.generateToken(userDetails);

       AuthResponse authResponse=AuthResponse.builder()
               .token(tokenValue)
               .expiresIn(86400)
               .build();
       return ResponseEntity.ok(authResponse);
    }
}
