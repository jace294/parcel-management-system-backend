package com.parcel.parcel_management_system.auth.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.parcel.parcel_management_system.auth.entity.Login;

public interface LoginRepository extends JpaRepository<Login, Integer> {

    Login findByUsernameAndPassword(String username, String password);
}