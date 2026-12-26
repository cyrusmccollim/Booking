package org.example.booking.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "seat")
public class Seat {
    @Id
    private Long id;

    @Column(name = "section")
    private String section;

    @Column(name = "row_num")
    private Integer rowNum;

    @Column(name = "seat_num")
    private Integer seatNum;

    @Column(name = "venue_id")
    private Long venueId;

    protected Seat() {
    }

    public Long getId() {
        return id;
    }

    public String getSection() {
        return section;
    }

    public Integer getRowNum() {
        return rowNum;
    }

    public Integer getSeatNum() {
        return seatNum;
    }

    public Long getVenueId() {
        return venueId;
    }
}