package com.example.oberlo.services;

import com.example.oberlo.dtos.request.CarRequestDto;
import com.example.oberlo.dtos.request.ModelRequestDto;
import com.example.oberlo.dtos.response.CarResponseDto;
import com.example.oberlo.dtos.response.ModelResponseDto;

import java.util.List;

public interface IModelService {
    ModelResponseDto createModel (ModelRequestDto ModelRequestDto);
    ModelResponseDto updateModel(Long id,ModelRequestDto ModelRequestDto);
    ModelResponseDto getModelbyId(Long id);
    void  deleteModel(Long id);
    List<ModelResponseDto> getAllModels();
}
