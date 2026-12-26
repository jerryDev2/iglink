
package com.example.demo.repository;

import com.example.demo.entity.LoginActivity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LoginActivityRepository
        extends JpaRepository<LoginActivity, Long> {

}
