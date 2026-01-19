package com.example.videoria.controllers;

import com.example.videoria.dtos.AuthController.RegisterRequest;
import com.example.videoria.dtos.AuthController.RegisterResponse;
import com.example.videoria.models.User;
import com.example.videoria.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {
    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public RegisterResponse register(@RequestBody RegisterRequest dto) {
        User user = userService.createUser(dto);
        return new RegisterResponse(user.getEmail(), user.getRole());
    }
}
