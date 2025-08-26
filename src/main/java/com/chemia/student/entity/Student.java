package com.chemia.student.entity;

import com.chemia.student.enums.Course;
import com.chemia.student.enums.Department;
import com.chemia.student.enums.Role;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import com.fasterxml.jackson.annotation.JsonProperty;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // primary key

    @Column(unique = true)
    private Long rollNumber; // new roll number field

    private String name;

    @Column(unique = true)
    private String email;

    private String phone;

    // 🔑 FIX: Don't expose password in JSON response
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String password;

    @Enumerated(EnumType.STRING)
    private Course course;

    @Enumerated(EnumType.STRING)
    private Department department;

    @Enumerated(EnumType.STRING)
    private Role role = Role.STUDENT;
}
