package com.chemia.student.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.chemia.student.entity.Admin;

import java.util.Optional;

public interface AdminRepository extends JpaRepository<Admin, Long> {
    Optional<Admin> findByEmail(String email);
}

