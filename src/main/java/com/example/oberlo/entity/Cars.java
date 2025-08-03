package com.example.oberlo.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name="cars")

public class Cars {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private String carId;
    @Column(nullable = false)
    private String carName;
    private String description;
    private String imageUrl;
    private long price;
    private Integer year;
    @ManyToOne
    @JoinColumn(name="models_id",nullable = false)
    private Models models;
}
