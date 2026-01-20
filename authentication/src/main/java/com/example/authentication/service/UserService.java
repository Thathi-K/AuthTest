package com.example.authentication.service;

import com.example.authentication.model.User;
import com.example.authentication.record.UserRequest;

public interface UserService {

    public User createUser(UserRequest request);

}
