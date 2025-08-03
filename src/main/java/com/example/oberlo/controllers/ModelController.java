package com.example.oberlo.controllers;

import com.example.oberlo.dtos.request.ModelRequestDto;
import com.example.oberlo.dtos.response.ModelResponseDto;
import com.example.oberlo.services.IModelService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
//@RequiredArgsConstructor
@RequestMapping("api/models/")
public class ModelController {
    private final IModelService iModelService;

    public ModelController(IModelService iModelService) {
        this.iModelService = iModelService;
    }

    @PostMapping
    ModelResponseDto createModel (ModelRequestDto ModelRequestDto){
      return null;
    };
    @PutMapping
    ModelResponseDto updateModel(Long id,ModelRequestDto ModelRequestDto){
        return null;
    };
    @GetMapping("{id}")//asagidaki ile eyni olmalidi
    ModelResponseDto getModelbyId(Long id){
        return null;
    };
    @DeleteMapping
    void  deleteModel(Long id){

    };
    @GetMapping
    List<ModelResponseDto> getAllModels(){
        return null;
    };
}
//HTTP metodları get,post,update(put),delete en cox istifade olunanlardı.