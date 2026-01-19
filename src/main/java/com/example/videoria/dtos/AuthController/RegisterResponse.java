package com.example.videoria.dtos.AuthController;

import com.example.videoria.models.UserRole;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class RegisterResponse {
    public String email;
    public UserRole role;
}
