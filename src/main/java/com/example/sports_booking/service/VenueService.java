package com.example.sports_booking.service;

import com.example.sports_booking.Entity.Sport;
import com.example.sports_booking.Entity.Venue;
import com.example.sports_booking.dto.CreateVenueRequest;
import com.example.sports_booking.repository.SportRepository;
import com.example.sports_booking.repository.VenueRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VenueService {

    private final VenueRepository venueRepository;
    private final SportRepository sportRepository;

    public VenueService(VenueRepository venueRepository, SportRepository sportRepository) {
        this.venueRepository = venueRepository;
        this.sportRepository = sportRepository;
    }

    public Venue createVenue(CreateVenueRequest request) {
        Sport sport = sportRepository.findBySportCode(request.sportCode)
                .orElseThrow(() -> new RuntimeException("Invalid sport code"));

        Venue venue = new Venue();
        venue.setName(request.name);
        venue.setSport(sport);

        return venueRepository.save(venue);
    }

    public List<Venue> listVenues() {
        return venueRepository.findAll();
    }
}
