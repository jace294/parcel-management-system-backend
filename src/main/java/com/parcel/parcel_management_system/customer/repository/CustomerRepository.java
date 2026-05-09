package com.parcel.parcel_management_system.customer.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.parcel.parcel_management_system.customer.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Integer> {

}
