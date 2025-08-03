package com.example.oberlo.services.impl;

import com.example.oberlo.dtos.request.UserRequestDto;
import com.example.oberlo.dtos.response.ModelResponseDto;
import com.example.oberlo.dtos.response.UserResponseDto;
import com.example.oberlo.repositories.UserRepository;
import com.example.oberlo.services.IUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements IUserService {

    @Override
    public UserResponseDto createUser(UserRequestDto UserRequestDto) {
        return null;
    }

    @Override
    public UserResponseDto updateUser(Long id, UserRequestDto UserRequestDto) {
        return null;
    }

    @Override
    public UserResponseDto getUserById(Long id) {
        return null;
    }

    @Override
    public void deleteUser(Long id) {

    }

    @Override
    public List<ModelResponseDto> getAllUsers() {
        return List.of();
    }
}