package com.chemia.student.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.chemia.student.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
	Optional<Student> findByEmailIgnoreCase(String email);
    Optional<Student> findByRollNumber(Long rollNumber);
    List<Student> findByNameContainingIgnoreCase(String name);
}