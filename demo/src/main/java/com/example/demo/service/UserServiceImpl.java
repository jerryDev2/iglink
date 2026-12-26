package com.example.demo.service;

import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository){
        this.userRepository = userRepository;
    }
    @Override
    @Transactional
    public User save(User theUser) {
        return userRepository.save(theUser);
    }

    @Override
    public List<User> findAll() {
        return userRepository.findAll();
    }

    @Override
    public User findById(long theId) {
        Optional<User> result = userRepository.findById(theId);
        User theUser;
        if (result.isPresent()){
            theUser = result.get();
        } else throw new RuntimeException("the user id not found: " + theId);
        return theUser;
    }

    @Override
    public String DeleteById(long theId) {
        userRepository.deleteById(theId);
        return "Successfully deleted the user";
    }
}
