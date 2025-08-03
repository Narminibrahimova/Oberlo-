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
@Table(name="models")
public class Models {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String models_name;
}
