package com.example.sports_booking.repository;

import com.example.sports_booking.Entity.Venue;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VenueRepository extends JpaRepository<Venue, Long> {
    List<Venue> findBySport_SportCode(String sportCode);
}
