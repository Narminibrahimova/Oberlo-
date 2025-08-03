package com.example.oberlo.controllers;

import com.example.oberlo.dtos.request.CarRequestDto;
import com.example.oberlo.dtos.response.CarResponseDto;
import com.example.oberlo.entity.Models;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/Car/")

public class CarController {
    
    @PostMapping
    CarResponseDto createCar (CarRequestDto carRequestDto){
        return null;
    };

    @PutMapping
    CarResponseDto updateCar(Long id, CarRequestDto carRequestDto){
        return null;
    };

    @GetMapping("{id}")
    CarResponseDto getCarbyId(Long id){
        return null;
    };

    @DeleteMapping
    void  deleteCar(Long id){

    };

    @GetMapping
    List<CarResponseDto> getAllCars(){
        return null;
    };

    @GetMapping("{model}")
    List<CarResponseDto> getCarsByModels(Models model){
        return null;
    };//modele gore cagirma


    @GetMapping("{year}")
    List<CarResponseDto> getCarsByYear(Integer year){
        return null;
    };
}
