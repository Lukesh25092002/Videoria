package com.example.videoria.services;

import com.example.videoria.dtos.AuthController.RegisterRequest;
import com.example.videoria.dtos.UserController.UpdateUserProfileRequest;
import com.example.videoria.exceptions.UserNotFoundException;
import com.example.videoria.models.User;
import com.example.videoria.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public User createUser(RegisterRequest dto) {
        User user = new User(dto.email, dto.role, passwordEncoder.encode(dto.password));
        return userRepository.save(user);
    }

    public User fetchUserById(Long userId) {
        return userRepository.findById(userId).orElseThrow(() -> new UserNotFoundException("User not found: " + userId));
    }

    public User fetchUserByEmail(String email) {
        return userRepository.findByEmail(email).orElseThrow(() -> new UserNotFoundException("User not found: " + email));
    }

    public List<User> fetchAllUsers() {
        return userRepository.findAll();
    }

    public User updateUserProfile(Long userId, UpdateUserProfileRequest dto) {
        User user = userRepository.findById(userId).orElseThrow(() -> new UserNotFoundException("User not found: " + userId));
        if(dto.firstName!=null)  user.setFirstName(dto.firstName);
        if(dto.lastName!=null)  user.setLastName(dto.lastName);

        return userRepository.save(user);
    }

    public void deleteUser(Long userId) {
        userRepository.deleteById(userId);
    }
}
