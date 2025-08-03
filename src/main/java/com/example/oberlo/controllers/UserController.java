package com.example.oberlo.controllers;

import com.example.oberlo.dtos.request.UserRequestDto;
import com.example.oberlo.dtos.response.ModelResponseDto;
import com.example.oberlo.dtos.response.UserResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/User/")
public class UserController {

    @PostMapping
    UserResponseDto createUser (UserRequestDto UserRequestDto){
        return null;
    };

    @PutMapping
    UserResponseDto updateUser(Long id, UserRequestDto UserRequestDto){
        return null;
    };

    @GetMapping("{id}")
    UserResponseDto getUserById(Long id){
        return null;
    };

    @DeleteMapping
    void  deleteUser(Long id){
    };

    @GetMapping
    List<ModelResponseDto> getAllUsers(){
        return null;
    };
}
