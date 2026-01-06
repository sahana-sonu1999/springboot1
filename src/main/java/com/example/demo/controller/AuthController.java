package com.example.demo.controller;

import com.example.demo.JWT.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {
    @Autowired
    private JwtUtil jwtUtil;

    // Simple login endpoint (no DB check for now)
    @PostMapping("/login")
    public Map<String, String> login(@RequestBody Map<String, String> user) {
        String username = user.get("username");
        String password = user.get("password");

        Map<String, String> response = new HashMap<>();

        // Hardcoded validation (replace with DB/user service check)
        if ("user".equals(username) && "pass".equals(password)) {
            String token = jwtUtil.generateToken(username);
            response.put("token", token);
        } else {
            response.put("error", "Invalid username or password");
        }

        return response;
    }
    @GetMapping("/hello")
    public String hello() {
        return "Hello! You have accessed a secured endpoint.";
    }
}
