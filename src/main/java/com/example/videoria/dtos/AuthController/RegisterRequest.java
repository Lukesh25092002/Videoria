package com.example.videoria.dtos.AuthController;

import com.example.videoria.models.UserRole;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.ToString;

@ToString
public class RegisterRequest {
    @JsonProperty(required = true)
    public String email;

    @JsonProperty(required = true)
    public String password;

    @JsonProperty(value = "role")
    public UserRole role = UserRole.USER;
}
