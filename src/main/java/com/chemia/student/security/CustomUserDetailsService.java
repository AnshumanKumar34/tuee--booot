package com.chemia.student.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.chemia.student.entity.Admin;
import com.chemia.student.entity.Student;
import com.chemia.student.repository.AdminRepository;
import com.chemia.student.repository.StudentRepository;
@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private AdminRepository adminRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        // Check Admin
        Admin admin = adminRepository.findByEmail(email).orElse(null);
        if (admin != null) {
            return User.builder()
                    .username(admin.getEmail())
                    .password(admin.getPassword())
                    .authorities("ROLE_" + admin.getRole().name())   // ✅ Add ROLE_ prefix
                    .build();
        }

        // Check Student
        Student student = studentRepository.findByEmailIgnoreCase(email).orElse(null);
        if (student != null) {
            return User.builder()
                    .username(student.getEmail())
                    .password(student.getPassword())
                    .authorities("ROLE_" + student.getRole().name())  // ✅ Add ROLE_ prefix
                    .build();
        }

        throw new UsernameNotFoundException("User not found with email: " + email);
    }
}