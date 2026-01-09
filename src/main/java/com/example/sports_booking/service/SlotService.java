package com.example.sports_booking.service;

import com.example.sports_booking.Entity.Slot;
import com.example.sports_booking.Entity.Venue;
import com.example.sports_booking.dto.CreateSlotRequest;
import com.example.sports_booking.repository.SlotRepository;
import com.example.sports_booking.repository.VenueRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class SlotService {

    private final SlotRepository slotRepository;
    private final VenueRepository venueRepository;

    public SlotService(SlotRepository slotRepository, VenueRepository venueRepository) {
        this.slotRepository = slotRepository;
        this.venueRepository = venueRepository;
    }

    public Slot createSlot(Long venueId, CreateSlotRequest request) {
        Venue venue = venueRepository.findById(venueId)
                .orElseThrow(() -> new RuntimeException("Venue not found"));

        List<Slot> overlaps = slotRepository.findOverlappingSlots(
                venueId, request.startTime, request.endTime);

        if (!overlaps.isEmpty()) {
            throw new RuntimeException("Slot overlaps with existing slot");
        }

        Slot slot = new Slot();
        slot.setVenue(venue);
        slot.setStartTime(request.startTime);
        slot.setEndTime(request.endTime);
        slot.setStatus(Slot.Status.AVAILABLE);

        return slotRepository.save(slot);
    }
    public List<Venue> getAvailableVenues(
            String sportCode,
            LocalDateTime startTime,
            LocalDateTime endTime
    ) {
        return slotRepository.findAvailableVenues(
                sportCode, startTime, endTime
        );
    }

}
