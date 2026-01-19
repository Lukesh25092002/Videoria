package com.example.videoria.models;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Data;
import lombok.Setter;

@Entity
@Data
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(AccessLevel.NONE)
    private Long id;

    @Column(name = "first_name")
    private String firstName;

    @Column(name = "last_name")
    private String lastName;

    @Setter(AccessLevel.NONE)
    private String email;

    private String password;

    @Setter(AccessLevel.NONE)
    @Enumerated(EnumType.STRING)
    private UserRole role;

    public User() {}

    public User(String email, UserRole role, String password) {
        this.id = null;
        this.email = email;
        this.role = role;
        this.password = password;
    }
}
