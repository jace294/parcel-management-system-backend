package com.parcel.parcel_management_system.booking.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.parcel.parcel_management_system.booking.entity.Booking;
import com.parcel.parcel_management_system.booking.service.BookingService;
import com.parcel.parcel_management_system.booking.entity.DeliveryStatus;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/booking")
@CrossOrigin("*")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @PostMapping("/create/{customerId}")
    public Booking createBooking(@PathVariable int customerId,
                                 @RequestBody Booking booking) {

        return bookingService.createBooking(customerId, booking);
    }

    @GetMapping("/track/{bookingId}")
    public Booking trackBooking(@PathVariable int bookingId) {

        return bookingService.trackBooking(bookingId);
    }

    @GetMapping("/history/{customerId}")
    public List<Booking> bookingHistory(@PathVariable int customerId) {

        return bookingService.bookingHistory(customerId);
    }
    @PutMapping("/status/{bookingId}")
    public Booking updateStatus(@PathVariable int bookingId,
            @RequestParam DeliveryStatus status) {

        return bookingService.updateStatus(bookingId, status);
    }
    @PutMapping("/times/{bookingId}")
    public Booking updateTimes(
            @PathVariable int bookingId,
            @RequestParam String pickupTime,
            @RequestParam String dropTime) {

        return bookingService.updateTimes(
                bookingId,
                LocalDateTime.parse(pickupTime),
                LocalDateTime.parse(dropTime));
    }
}