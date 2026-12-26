package com.example.demo.service;

import com.example.demo.entity.User;
import org.springframework.stereotype.Service;

import java.util.List;


public interface UserService {

    User save (User theUser);
    List<User> findAll();
    User findById(long theId);
    String DeleteById(long theId);

}
