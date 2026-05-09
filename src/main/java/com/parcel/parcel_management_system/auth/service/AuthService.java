package com.parcel.parcel_management_system.auth.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.parcel.parcel_management_system.auth.entity.Login;
import com.parcel.parcel_management_system.auth.entity.LoginRequest;
import com.parcel.parcel_management_system.auth.repository.LoginRepository;

@Service
public class AuthService {

    @Autowired
    private LoginRepository loginRepository;

    public Login login(LoginRequest request) {

        return loginRepository.findByUsernameAndPassword(
                request.getUsername(),
                request.getPassword());
    }
}