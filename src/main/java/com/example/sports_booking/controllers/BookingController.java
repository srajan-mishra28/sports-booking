package com.example.sports_booking.controllers;

import com.example.sports_booking.Entity.Booking;
import com.example.sports_booking.dto.CreateBookingRequest;
import com.example.sports_booking.service.BookingService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bookings")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping
    public Booking book(@RequestBody CreateBookingRequest request) {
        return bookingService.bookSlot(request);
    }

    @PutMapping("/{id}/cancel")
    public void cancel(@PathVariable Long id) {
        bookingService.cancelBooking(id);
    }
}
