package com.example.sports_booking.service;

import com.example.sports_booking.Entity.Booking;
import com.example.sports_booking.Entity.Slot;
import com.example.sports_booking.dto.CreateBookingRequest;
import com.example.sports_booking.repository.BookingRepository;
import com.example.sports_booking.repository.SlotRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class BookingService {

    private final SlotRepository slotRepository;
    private final BookingRepository bookingRepository;

    public BookingService(SlotRepository slotRepository, BookingRepository bookingRepository) {
        this.slotRepository = slotRepository;
        this.bookingRepository = bookingRepository;
    }

    @Transactional
    public Booking bookSlot(CreateBookingRequest request) {
        Slot slot = slotRepository.findByIdForUpdate(request.slotId)
                .orElseThrow(() -> new RuntimeException("Slot not found"));

        if (slot.getStatus() != Slot.Status.AVAILABLE) {
            throw new RuntimeException("Slot already booked");
        }

        slot.setStatus(Slot.Status.BOOKED);

        Booking booking = new Booking();
        booking.setSlot(slot);
        booking.setStatus(Booking.Status.CONFIRMED);

        return bookingRepository.save(booking);
    }

    @Transactional
    public void cancelBooking(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        booking.setStatus(Booking.Status.CANCELLED);
        booking.getSlot().setStatus(Slot.Status.AVAILABLE);
    }
}
