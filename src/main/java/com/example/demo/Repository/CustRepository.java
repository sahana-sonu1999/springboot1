package com.example.demo.Repository;

import com.example.demo.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CustRepository extends JpaRepository<User, Long> {

    List<User> findByUsername(String username);
}

