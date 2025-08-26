package com.chemia.student.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.chemia.student.entity.Admin;
import com.chemia.student.repository.AdminRepository;

import java.util.Optional;

@Service
public class AdminService {

    @Autowired
    private AdminRepository adminRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // ✅ Create or Update Admin (profile)
    public Admin saveAdmin(Admin admin) {
        if (admin.getPassword() != null && !admin.getPassword().startsWith("$2a$")) {
            admin.setPassword(passwordEncoder.encode(admin.getPassword()));
        }
        return adminRepository.save(admin);
    }

    // ✅ Get Admin by ID (for profile)
    public Optional<Admin> getAdminById(Long id) {
        return adminRepository.findById(id);
    }

}
