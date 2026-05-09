package com.parcel.parcel_management_system.customer.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.parcel.parcel_management_system.customer.entity.Customer;
import com.parcel.parcel_management_system.customer.entity.RegisterRequest;
import com.parcel.parcel_management_system.customer.service.CustomerService;

@RestController
@RequestMapping("/customer")
@CrossOrigin("*")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @PostMapping("/register")
    public Customer registerCustomer(@RequestBody RegisterRequest request) {

        return customerService.registerCustomer(request);
    }
}