package com.parcel.parcel_management_system.booking.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.parcel.parcel_management_system.booking.entity.Booking;
import com.parcel.parcel_management_system.booking.entity.DeliveryStatus;
import com.parcel.parcel_management_system.booking.entity.DeliveryType;
import com.parcel.parcel_management_system.booking.repository.BookingRepository;
import com.parcel.parcel_management_system.customer.entity.Customer;
import com.parcel.parcel_management_system.customer.repository.CustomerRepository;


@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private CustomerRepository customerRepository;

    public Booking createBooking(int customerId, Booking booking) {

        Customer customer = customerRepository.findById(customerId).orElse(null);

        booking.setCustomer(customer);

        booking.setBookingDate(LocalDateTime.now());

        booking.setDeliveryStatus(DeliveryStatus.BOOKED);

        double amount;

        if (booking.getDeliveryType() == DeliveryType.EXPRESS) {
            amount = booking.getParcelWeight() * 100;
        } else {
            amount = booking.getParcelWeight() * 50;
        }

        booking.setAmount(amount);

        booking.setInvoiceNumber(UUID.randomUUID().toString());

        return bookingRepository.save(booking);
    }

    public Booking trackBooking(int bookingId) {

        return bookingRepository.findById(bookingId).orElse(null);
    }

    public List<Booking> bookingHistory(int customerId) {

        return bookingRepository.findByCustomerCustomerId(customerId);
    }
    public Booking updateStatus(int bookingId,
            DeliveryStatus status) {

        Booking booking = bookingRepository
                .findById(bookingId)
                .orElse(null);

        if (booking != null) {

            booking.setDeliveryStatus(status);

            return bookingRepository.save(booking);
        }

        return null;
    }
    public Booking updateTimes(
            int bookingId,
            LocalDateTime pickupTime,
            LocalDateTime dropTime) {

        Booking booking =
                bookingRepository
                .findById(bookingId)
                .orElse(null);

        if (booking != null) {

            booking.setPickupTime(pickupTime);

            booking.setDropTime(dropTime);

            return bookingRepository.save(booking);
        }

        return null;
    }
}