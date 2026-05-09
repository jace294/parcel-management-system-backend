package com.parcel.parcel_management_system.customer.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.parcel.parcel_management_system.auth.entity.Login;
import com.parcel.parcel_management_system.auth.repository.LoginRepository;
import com.parcel.parcel_management_system.customer.entity.Customer;
import com.parcel.parcel_management_system.customer.entity.RegisterRequest;
import com.parcel.parcel_management_system.customer.repository.CustomerRepository;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private LoginRepository loginRepository;

    public Customer registerCustomer(RegisterRequest request) {

        Customer customer = request.getCustomer();

        Customer savedCustomer = customerRepository.save(customer);

        Login login = new Login();

        login.setUsername(request.getUsername());
        login.setPassword(request.getPassword());
        login.setRole("CUSTOMER");
        login.setCustomer(savedCustomer);

        loginRepository.save(login);

        return savedCustomer;
    }
}