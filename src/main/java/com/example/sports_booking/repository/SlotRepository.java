package com.example.sports_booking.repository;

import com.example.sports_booking.Entity.Slot;
import com.example.sports_booking.Entity.Venue;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface SlotRepository extends JpaRepository<Slot, Long> {

    @Query("""
        SELECT s FROM Slot s
        WHERE s.venue.id = :venueId
        AND s.startTime < :endTime
        AND s.endTime > :startTime
    """)
    List<Slot> findOverlappingSlots(
            @Param("venueId") Long venueId,
            @Param("startTime") LocalDateTime startTime,
            @Param("endTime") LocalDateTime endTime
    );

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT s FROM Slot s WHERE s.id = :id")
    Optional<Slot> findByIdForUpdate(@Param("id") Long id);

    @Query("""
    SELECT DISTINCT s.venue
    FROM Slot s
    WHERE s.venue.sport.sportCode = :sportCode
      AND s.status = com.example.sports_booking.Entity.Slot.Status.AVAILABLE
      AND s.startTime < :endTime
      AND s.endTime > :startTime
""")
    List<Venue> findAvailableVenues(
            @Param("sportCode") String sportCode,
            @Param("startTime") LocalDateTime startTime,
            @Param("endTime") LocalDateTime endTime
    );
}
