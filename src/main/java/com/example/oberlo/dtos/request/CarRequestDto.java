package com.example.oberlo.dtos.request;
import com.example.oberlo.entity.Models;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CarRequestDto {
    private String carName;
    private String description;
    private String imageUrl;
    private long price;
    private Integer year;
    private String models;
}
