package com.example.authentication.controller;

import com.example.authentication.dto.UserDto;
import com.example.authentication.dto.UserRequestDto;
import com.example.authentication.mapper.UserMapper;
import com.example.authentication.model.User;
import com.example.authentication.record.UserRequest;
import com.example.authentication.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/users")
public class UserController {

    private final UserService userService;

    private final UserMapper userMapper;

    public UserController(UserService userService, UserMapper userMapper) {
        this.userService = userService;
        this.userMapper = userMapper;
    }

    @PostMapping
    public ResponseEntity<UserDto> createUser(
            @Valid @RequestBody UserRequestDto requestDto){

        UserRequest userRequest=userMapper.fromDto(requestDto);
        User user=userService.createUser(userRequest);
        UserDto createdUser=userMapper.toDto(user);

        return new ResponseEntity<>(createdUser, HttpStatus.CREATED);

    }
}
