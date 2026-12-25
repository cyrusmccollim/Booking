-- three venues in two cities
INSERT INTO venue (id, name, city)
VALUES
(1, 'Grand Hall', 'Seattle'),
(2, 'Riverside Arena', 'Seattle'),
(3, 'Harbor Theatre', 'Portland');

-- 300 seats each venue
INSERT INTO seat (id, section, row_num, seat_num, venue_id)
WITH RECURSIVE
    seat_rows(row_num) AS (
        SELECT 1
        UNION ALL
        SELECT row_num + 1 FROM seat_rows WHERE row_num < 10
    ),
    seat_numbers(seat_num) AS (
        SELECT 1
        UNION ALL
        SELECT seat_num + 1 FROM seat_numbers WHERE seat_num < 10
    ),
    sections(section) AS (
        SELECT 'A' UNION ALL SELECT 'B' UNION ALL SELECT 'C'
    )
SELECT
    ROW_NUMBER() OVER (ORDER BY venue.id, section, row_num, seat_num),
    section,
    row_num,
    seat_num,
    venue.id
FROM venue
    CROSS JOIN sections
    CROSS JOIN seat_rows
    CROSS JOIN seat_numbers;

-- ten events
INSERT INTO event (id, name, start_time, ticket_price, venue_id)
VALUES
(1, 'Jazz Night', '2026-11-10 19:00:00', 4500, 1),
(2, 'Tech Expo', '2027-03-15 09:00:00', 2500, 2),
(3, 'Comedy Club', '2025-06-20 20:00:00', 3000, 3),
(4, 'Symphony Gala', '2028-01-08 18:30:00', 8000, 1),
(5, 'Indie Fest', '2027-07-04 12:00:00', 6000, 2),
(6, 'Riverside Jazz Brunch', '2027-09-12 11:00:00', 3500, 2),
(7, 'Harbor Film Night', '2027-10-30 19:30:00', 2000, 3),
(8, 'Winter Lights', '2028-12-01 17:00:00', 5500, 1),
(9, 'Spring Poetry Slam', '2028-04-22 20:00:00', 1500, 3),
(10, 'Summer Sound Fest', '2028-08-18 16:00:00', 7000, 2);




