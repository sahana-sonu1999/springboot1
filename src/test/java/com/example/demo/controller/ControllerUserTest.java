package com.example.demo.controller;

import com.example.demo.Entity.Entity;
import com.example.demo.Entity.User;
import com.example.demo.Repository.CustRepository;
import com.example.demo.Repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

public class ControllerUserTest {
    @Mock
    private CustRepository cust;

    @InjectMocks
    private ControllerUser user;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void getuser(){
        List<User> mockUsers= Arrays.asList( new User("Tejus Gouda","+919880850725","Basavana Hali"),new User("Rajesh SB","+919880850725","Basavana Hali"));
        when(cust.findAll()).thenReturn(mockUsers);
        Map<String,List<User>> response = user.get();
        assertTrue(response.containsKey("userList"));
        assertEquals("Rajesh SB", response.get("userList").get(1).getUsername());
        verify(cust, times(1)).findAll();

    }
}
