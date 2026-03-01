package com.example.demo.entity;


import com.example.demo.repository.StudentRepository;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Generated;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="students")
@Data
@NoArgsConstructor
@AllArgsConstructor

public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstName;
    private String lastName;

    @Column(unique = true)
    private String email;

    private int age;

    @OneToOne(cascade = CascadeType.ALL)       //каскад ALL значит: удалим студента то удалится профиль
    @JoinColumn(name = "profile_id", referencedColumnName = "id")
    private StudentProfile profile;

    @ManyToMany(fetch = FetchType.EAGER)
    // третья таблица-посредник для мэни ту мэни
    @JoinTable(
            name = "student_courses",       //так будет называться эта третья таблица
            joinColumns = @JoinColumn(name = "student_id"),
            inverseJoinColumns = @JoinColumn(name = "course_id")
    )
    private List<Course> courses = new ArrayList<>();
}
