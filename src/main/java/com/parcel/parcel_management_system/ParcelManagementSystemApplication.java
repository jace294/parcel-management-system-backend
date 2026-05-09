package com.parcel.parcel_management_system;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.parcel.parcel_management_system.auth.entity.Login;
import com.parcel.parcel_management_system.auth.repository.LoginRepository;

@SpringBootApplication
public class ParcelManagementSystemApplication
        implements CommandLineRunner {

    @Autowired
    private LoginRepository loginRepository;

    public static void main(String[] args) {

        SpringApplication.run(
                ParcelManagementSystemApplication.class,
                args);
    }

    @Override
    public void run(String... args) throws Exception {

        Login admin =
                loginRepository
                .findByUsernameAndPassword(
                        "admin",
                        "admin123");

        if (admin == null) {

            Login login = new Login();

            login.setUsername("admin");
            login.setPassword("admin123");
            login.setRole("ADMIN");

            loginRepository.save(login);
        }
    }
}