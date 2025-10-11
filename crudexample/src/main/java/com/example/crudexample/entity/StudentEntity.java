package com.example.crudexample.entity;

import com.example.crudexample.enums.GenderEnum;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "student")
@Getter
@Setter
public class StudentEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(name = "name")
    private String name;
    @Column(name = "surname")
    private String surname;
    @Column(name = "age")

    private Integer age;

    @Column(name = "gender")
    @Enumerated(EnumType.STRING)
    private GenderEnum gender;
}
