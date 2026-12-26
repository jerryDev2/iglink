
package com.example.demo.service;

import com.example.demo.entity.Admin;
import com.example.demo.repository.AdminRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AdminService {

    private final AdminRepository adminRepository;
    private final PasswordEncoder passwordEncoder;

    public AdminService(
            AdminRepository adminRepository,
            PasswordEncoder passwordEncoder) {

        this.adminRepository = adminRepository;
        this.passwordEncoder = passwordEncoder;
    }
    public Admin getAdminDetails() {
        return adminRepository.findFirstByOrderByAdminIdAsc()
                .orElseThrow(() ->
                        new RuntimeException("Admin account not found"));
    }

    public boolean login(String rawPassword) {

        Admin admin = adminRepository.findFirstByOrderByAdminIdAsc()
                .orElseThrow(() ->
                        new RuntimeException("Admin account has not been created"));

        return passwordEncoder.matches(rawPassword, admin.getPassword());
    }
    public boolean changePassword(String oldPassword, String newPassword) {

        Admin admin = adminRepository.findFirstByOrderByAdminIdAsc()
                .orElseThrow(() ->
                        new RuntimeException("Admin account not found"));

        // Check whether the old password is correct
        if (!passwordEncoder.matches(oldPassword, admin.getPassword())) {
            return false;
        }

        // Encode and save the new password
        admin.setPassword(passwordEncoder.encode(newPassword));
        adminRepository.save(admin);

        return true;
    }




    public Admin createAdmin(Admin admin) {

        if (adminRepository.findByEmail(admin.getEmail()).isPresent()) {
            throw new RuntimeException("Admin email already exists");
        }

        admin.setPassword(passwordEncoder.encode(admin.getPassword()));

        return adminRepository.save(admin);
    }

    public Optional<Admin> findByEmail(String email) {
        return adminRepository.findByEmail(email);
    }
}
