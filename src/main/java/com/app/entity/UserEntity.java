package com.app.entity;

import com.app.request.SignupRequest;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "users")
@Data
public class UserEntity {
    @Id
    @GeneratedValue
    private Long id;
    private String name;
    private String email;
    private String password;

    public UserEntity(SignupRequest request, String encodedPassword) {
        this.name = request.getName();
        this.email = request.getEmail();
        this.password = encodedPassword;
    }
}
