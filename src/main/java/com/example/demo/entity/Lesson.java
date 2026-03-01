package com.example.demo.entity;


import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Lesson {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String topic;
    private Integer duration;

    @ManyToOne
    @JoinColumn(name = "course_id") // к какому курсу принадлежит урок
    @com.fasterxml.jackson.annotation.JsonIgnore
    private Course course;
}
