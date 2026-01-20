package com.example.authentication.mapper.implementation;

import com.example.authentication.dto.UserDto;
import com.example.authentication.dto.UserRequestDto;
import com.example.authentication.mapper.UserMapper;
import com.example.authentication.model.User;
import com.example.authentication.record.UserRequest;
import org.springframework.stereotype.Component;

@Component
public class UserMapperImpl implements UserMapper {


    @Override
    public UserRequest fromDto(UserRequestDto dto) {
        return new UserRequest(dto.username(), dto.email(), dto.password());
    }

    @Override
    public UserDto toDto(User user) {
        return new UserDto(user.getId(),user.getUsername(), user.getEmail());
    }
}
