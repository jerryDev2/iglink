package com.example.demo.controller;

import com.example.demo.entity.LoginActivity;
import com.example.demo.service.LoginActivityService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/activities")
@CrossOrigin(origins = "http://localhost:5174")
public class LoginActivityController {

    private final LoginActivityService loginActivityService;

    public LoginActivityController(LoginActivityService loginActivityService) {
        this.loginActivityService = loginActivityService;
    }

    @GetMapping
    public List<LoginActivity> getAllActivities() {
        return loginActivityService.findAll();
    }
}