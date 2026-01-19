package com.example.videoria.controllers;

import com.example.videoria.dtos.UserController.UpdateUserProfileRequest;
import com.example.videoria.exceptions.UserNotFoundException;
import com.example.videoria.models.User;
import com.example.videoria.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
@EnableMethodSecurity(prePostEnabled = true)
public class UserController {

    @Autowired
    public UserService userService;

    @GetMapping("")
    @PreAuthorize("hasRole('ADMIN')")
    public List<User> fetchAllUsers() {
        return userService.fetchAllUsers();
    }

    @GetMapping("/{userId}")
    public ResponseEntity<User> fetchUser(@PathVariable Long userId) {
        User user = userService.fetchUserById(userId);
        return new ResponseEntity<>(user, HttpStatus.OK);
    }

    @PutMapping("/profile")
    public User updateUserProfile(@RequestBody UpdateUserProfileRequest dto, Authentication authentication) {
        User user = userService.fetchUserByEmail(authentication.getName());
        return userService.updateUserProfile(user.getId(), dto);
    }

    @DeleteMapping("/{userId}")
    public void deleteUser(@PathVariable Long userId) {
        userService.deleteUser(userId);
    }


    @ResponseStatus(HttpStatus.NOT_FOUND)
    @ExceptionHandler(UserNotFoundException.class)
    public String handleUserNotFound(UserNotFoundException ex) {
        return ex.getMessage();
    }
}
