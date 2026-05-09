package com.parcel.parcel_management_system.booking.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.parcel.parcel_management_system.booking.entity.Booking;

public interface BookingRepository extends JpaRepository<Booking, Integer> {

    List<Booking> findByCustomerCustomerId(int customerId);
}