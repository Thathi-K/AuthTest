package com.example.authentication.mapper;

import com.example.authentication.dto.UserDto;
import com.example.authentication.dto.UserRequestDto;
import com.example.authentication.model.User;
import com.example.authentication.record.UserRequest;

public interface UserMapper {

    UserRequest fromDto(UserRequestDto dto);

    UserDto toDto(User user);

}
