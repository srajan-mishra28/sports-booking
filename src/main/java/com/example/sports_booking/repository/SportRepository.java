package com.example.sports_booking.repository;

import com.example.sports_booking.Entity.Sport;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SportRepository extends JpaRepository<Sport, Long> {
    Optional<Sport> findBySportCode(String sportCode);
}
