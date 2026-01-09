package com.example.sports_booking.controllers;

import com.example.sports_booking.Entity.Slot;
import com.example.sports_booking.Entity.Venue;
import com.example.sports_booking.dto.CreateSlotRequest;
import com.example.sports_booking.dto.CreateVenueRequest;
import com.example.sports_booking.service.SlotService;
import com.example.sports_booking.service.VenueService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/venues")
public class VenueController {

    private final VenueService venueService;
    private final SlotService slotService;

    public VenueController(VenueService venueService, SlotService slotService) {
        this.venueService = venueService;
        this.slotService = slotService;
    }

    @PostMapping
    public Venue createVenue(@RequestBody CreateVenueRequest request) {
        return venueService.createVenue(request);
    }

    @GetMapping
    public List<Venue> listVenues() {

        return venueService.listVenues();
    }

    @PostMapping("/{venueId}/slots")
    public Slot createSlot(
            @PathVariable Long venueId,
            @RequestBody CreateSlotRequest request
    ) {
        return slotService.createSlot(venueId, request);
    }
    @GetMapping("/available")
    public List<Venue> getAvailableVenues(
            @RequestParam String sportCode,
            @RequestParam LocalDateTime startTime,
            @RequestParam LocalDateTime endTime
    ) {
        return slotService.getAvailableVenues(
                sportCode, startTime, endTime
        );
    }

}
