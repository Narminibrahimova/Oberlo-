package com.example.oberlo.services.impl;

import com.example.oberlo.dtos.request.CarRequestDto;
import com.example.oberlo.dtos.response.CarResponseDto;
import com.example.oberlo.entity.Models;
import com.example.oberlo.repositories.CarRepository;
import com.example.oberlo.services.ICarService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
//@RequiredArgsConstructor
public class CarServiceImpl implements ICarService {

    private final CarRepository carRepository;

    public CarServiceImpl(CarRepository carRepository) {
        this.carRepository = carRepository;
    }

    @Override
    public CarResponseDto createCar(CarRequestDto carRequestDto) {
        return null;
    }

    @Override
    public CarResponseDto updateCar(Long id, CarRequestDto carRequestDto) {
        return null;
    }

    @Override
    public CarResponseDto getCarbyId(Long id) {
        return null;
    }

    @Override
    public void deleteCar(Long id) {

    }

    @Override
    public List<CarResponseDto> getAllCars() {
        return List.of();
    }

    @Override
    public List<CarResponseDto> getCarsByModels(Models model) {
        return List.of();
    }

    @Override
    public List<CarResponseDto> getCarsByYear(Integer year) {
        return List.of();
    }
}
