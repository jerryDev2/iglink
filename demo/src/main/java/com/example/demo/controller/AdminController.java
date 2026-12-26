
package com.example.demo.controller;

import com.example.demo.dto.AdminLoginRequest;
import com.example.demo.dto.AdminProfileResponse;
import com.example.demo.entity.Admin;
import com.example.demo.repository.LoginActivityRepository;
import com.example.demo.service.AdminService;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.demo.dto.ChangePasswordRequest;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(
        origins = "https://fashioncontesthub.vercel.app/",
        allowCredentials = "true"
)
public class AdminController {

    private final AdminService adminService;
    private final LoginActivityRepository loginActivityRepository;

    public AdminController(AdminService adminService, LoginActivityController loginActivityController, LoginActivityRepository loginActivityRepository) {
        this.adminService = adminService;
        this.loginActivityRepository = loginActivityRepository;

    }

    @PostMapping("/login")
    public String login(
            @RequestBody AdminLoginRequest request,
            HttpSession session) {

        boolean isLoggedIn =
                adminService.login(request.getPassword());

        if (isLoggedIn) {
            session.setAttribute("ADMIN_LOGGED_IN", true);
            return "Admin login successful";
        }

        return "Incorrect admin password";
    }

    @GetMapping("/check-session")
    public boolean checkSession(HttpSession session) {

        return Boolean.TRUE.equals(
                session.getAttribute("ADMIN_LOGGED_IN")
        );
    }
    @DeleteMapping("/clear-history")
    public ResponseEntity<?> clearAccountHistory(HttpSession session) {

        if (!Boolean.TRUE.equals(session.getAttribute("ADMIN_LOGGED_IN"))) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Admin login required");
        }

        loginActivityRepository.deleteAll();

        return ResponseEntity.ok("Account history cleared successfully");
    }

    @PostMapping("/change-password")
    public ResponseEntity<?> changePassword(
            @RequestBody ChangePasswordRequest request,
            HttpSession session) {

        if (!Boolean.TRUE.equals(session.getAttribute("ADMIN_LOGGED_IN"))) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Admin login required");
        }

        if (request.getNewPassword() == null ||
                request.getNewPassword().length() < 8) {
            return ResponseEntity.badRequest()
                    .body("New password must contain at least 8 characters");
        }

        boolean changed = adminService.changePassword(
                request.getOldPassword(),
                request.getNewPassword()
        );

        if (!changed) {
            return ResponseEntity.badRequest()
                    .body("Your old password is incorrect");
        }

        return ResponseEntity.ok("Password changed successfully");
    }


    @GetMapping("/profile")
    public ResponseEntity<?> getAdminProfile(HttpSession session) {

        if (!Boolean.TRUE.equals(session.getAttribute("ADMIN_LOGGED_IN"))) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Admin login required");
        }

        Admin admin = adminService.getAdminDetails();

        AdminProfileResponse response = new AdminProfileResponse(
                admin.getEmail(),
                admin.getUsername()
        );

        return ResponseEntity.ok(response);
    }
}