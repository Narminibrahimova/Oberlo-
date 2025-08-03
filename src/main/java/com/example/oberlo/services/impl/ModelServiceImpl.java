package com.example.oberlo.services.impl;

import com.example.oberlo.dtos.request.ModelRequestDto;
import com.example.oberlo.dtos.response.ModelResponseDto;
import com.example.oberlo.repositories.ModelRepository;
import com.example.oberlo.services.IModelService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ModelServiceImpl  implements IModelService {
    private final ModelRepository modelRepository;
    @Override
    public ModelResponseDto createModel(ModelRequestDto ModelRequestDto) {
        return null;
    }

    @Override
    public ModelResponseDto updateModel(Long id, ModelRequestDto ModelRequestDto) {
        return null;
    }

    @Override
    public ModelResponseDto getModelbyId(Long id) {
        return null;
    }

    @Override
    public void deleteModel(Long id) {

    }

    @Override
    public List<ModelResponseDto> getAllModels() {
        return List.of();
    }
}
