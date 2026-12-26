package org.example.booking.repository;

import org.example.booking.model.Event;
import org.example.booking.model.Seat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;

@Repository
public interface SeatRepository extends JpaRepository<Seat, Long> {
    @Query("SELECT s FROM Seat s INNER JOIN Event e ON s.venueId = e.venueId WHERE e.startTime > :cutoff AND :id = e.id")
    List<Seat> findSeatsByEventId(Long id, Instant cutoff);
}
