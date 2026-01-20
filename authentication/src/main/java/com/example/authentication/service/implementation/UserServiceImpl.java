package com.example.authentication.service.implementation;

import com.example.authentication.model.User;
import com.example.authentication.record.UserRequest;
import com.example.authentication.service.UserService;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {
    @Override
    public User createUser(UserRequest request) {
        return new User(request.username(), request.email());
    }
}
