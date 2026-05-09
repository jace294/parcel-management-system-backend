package com.parcel.parcel_management_system.auth.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.parcel.parcel_management_system.auth.entity.Login;
import com.parcel.parcel_management_system.auth.entity.LoginRequest;
import com.parcel.parcel_management_system.auth.service.AuthService;

@RestController
@RequestMapping("/auth")
@CrossOrigin("*")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/login")
    public Login login(@RequestBody LoginRequest request) {

        return authService.login(request);
    }
}