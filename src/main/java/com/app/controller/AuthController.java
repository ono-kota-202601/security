package com.app.controller;

import org.springframework.web.bind.annotation.RestController;

import com.app.auth.AuthService;
import com.app.entity.UserEntity;
import com.app.request.LoginRequest;
import com.app.request.SignupRequest;

import lombok.RequiredArgsConstructor;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;
    

    @PostMapping("/signup")
    public String signup(@RequestBody @Validated SignupRequest request) {
        String jwt = authService.signup(request);

        return "signup :" + jwt;
    }
    
    @PostMapping("/login")
    public String login(@RequestBody @Validated LoginRequest request) {
        return "login" + request;
    }

    @PostMapping("/logout")
    public String logout(){
        return "logout";
    }
}
