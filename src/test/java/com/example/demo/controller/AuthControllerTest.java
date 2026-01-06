package com.example.demo.controller;

import com.example.demo.JWT.JwtUtil;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

public class AuthControllerTest {

    @Mock
    private JwtUtil jwtUtil;

    @InjectMocks
    private AuthController authController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testLogin_ValidCredentials_ShouldReturnToken() {
        // Arrange
        String fakeToken = "mocked-jwt-token";
        when(jwtUtil.generateToken("user")).thenReturn(fakeToken);

        Map<String, String> request = Map.of("username", "user", "password", "pass");

        // Act
        Map<String, String> response = authController.login(request);

        // Assert
        assertTrue(response.containsKey("token"));
        assertEquals(fakeToken, response.get("token"));
        verify(jwtUtil, times(1)).generateToken("user");
    }

    @Test
    void testLogin_InvalidCredentials_ShouldReturnError() {
        // Arrange
        Map<String, String> request = Map.of("username", "wrong", "password", "bad");

        // Act
        Map<String, String> response = authController.login(request);

        // Assert
        assertTrue(response.containsKey("error"));
        assertEquals("Invalid username or password", response.get("error"));
        verify(jwtUtil, never()).generateToken(anyString());
    }
}
