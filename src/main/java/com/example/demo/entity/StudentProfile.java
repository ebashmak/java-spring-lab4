package com.example.demo.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor

public class StudentProfile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String address;
    private String phone;
    private LocalDate birthDate;


    @OneToOne(mappedBy = "profile")
    @com.fasterxml.jackson.annotation.JsonIgnore
    private Student student;    // ссылка на владельца данного профиля
}
