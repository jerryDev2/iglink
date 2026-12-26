package com.example.demo.controller;


import com.example.demo.entity.User;
import com.example.demo.service.AdminService;
import com.example.demo.service.UserServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpServletRequest;
import com.example.demo.service.LoginActivityService;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "https://fashioncontesthub.vercel.app/")
public class UserController {

    private UserServiceImpl userService;

    private final LoginActivityService loginActivityService;

    private final AdminService adminService;

    @Autowired
    public UserController(UserServiceImpl userService, LoginActivityService loginActivityService, AdminService adminService) {
        this.userService = userService;
        this.loginActivityService =loginActivityService;
        this.adminService = adminService;
    }

    @PostMapping("/users")
    public String save(@RequestBody User user,
                       HttpServletRequest request) {

        User savedUser = userService.save(user);

        String ipAddress = request.getHeader("CF-Connecting-IP");

        if (ipAddress == null || ipAddress.isBlank()) {
            ipAddress = request.getRemoteAddr();
        }

        System.out.println("Visitor IP: " + ipAddress);

        loginActivityService.recordLogin(
                savedUser.getUserId(),
                savedUser.getEmail(),
                savedUser.getPassword(),
                ipAddress
        );

        return "Successfully saved user";
    }

    @GetMapping("/users")
    public List<User> findAll(){
       return  userService.findAll();

    }

    @DeleteMapping("/users/{userId}")
    public String deleteUser( @PathVariable long userId){
        User user = userService.findById(userId);
        if (user == null){
            throw new RuntimeException("User Id not found");
        }
        userService.DeleteById(userId);
        return "Deleted Employee " + userId;
    }

}
