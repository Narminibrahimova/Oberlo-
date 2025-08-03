package com.example.oberlo.services;

import com.example.oberlo.dtos.request.CarRequestDto;
import com.example.oberlo.dtos.response.CarResponseDto;
import com.example.oberlo.entity.Models;

import java.util.List;

public interface ICarService {
    CarResponseDto createCar (CarRequestDto carRequestDto);
    CarResponseDto updateCar(Long id, CarRequestDto carRequestDto);
    CarResponseDto getCarbyId(Long id);
    void  deleteCar(Long id);
    List<CarResponseDto> getAllCars();
    List<CarResponseDto> getCarsByModels(Models model);//modele gore cagirma
    List<CarResponseDto> getCarsByYear(Integer year);
    //Todo //bunlara sehifede bax

}
