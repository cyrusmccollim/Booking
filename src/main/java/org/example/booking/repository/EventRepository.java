package org.example.booking.repository;

import org.example.booking.model.Event;
import org.jspecify.annotations.NullMarked;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

@Repository
public interface EventRepository extends JpaRepository<Event, Long> {
    @Query("SELECT e FROM Event e WHERE e.startTime > :cutoff ORDER BY e.startTime")
    List<Event> getAllByStartTime(Instant cutoff);

    @NullMarked
    @Query("SELECT e FROM Event e WHERE e.startTime > :cutoff AND :id = e.id")
    Optional<Event> findById(Long id, Instant cutoff);
}
