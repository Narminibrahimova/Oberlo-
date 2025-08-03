package com.example.oberlo.services;

import com.example.oberlo.dtos.request.ModelRequestDto;
import com.example.oberlo.dtos.request.UserRequestDto;
import com.example.oberlo.dtos.response.ModelResponseDto;
import com.example.oberlo.dtos.response.UserResponseDto;

import java.util.List;

public interface IUserService {
    UserResponseDto createUser (UserRequestDto UserRequestDto);
    UserResponseDto updateUser(Long id, UserRequestDto UserRequestDto);
    UserResponseDto getUserById(Long id);
    void  deleteUser(Long id);
    List<ModelResponseDto> getAllUsers();
}
