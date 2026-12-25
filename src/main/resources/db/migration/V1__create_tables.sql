-- Creates tables for venues, events and seats.
-- A venue has a name and a city.
CREATE TABLE venue (
    id INTEGER PRIMARY KEY,
    name TEXT NOT NULL,
    city TEXT NOT NULL
);

-- An event is one concert at one venue, with a name, a start time and a ticket price.
CREATE TABLE event (
    id BIGINT PRIMARY KEY,
    name TEXT NOT NULL,
    start_time TIMESTAMP NOT NULL,
    ticket_price BIGINT NOT NULL,
    venue_id INTEGER NOT NULL,
    FOREIGN KEY (venue_id) REFERENCES venue(id)
);

-- A venue has seats, and each seat has a section, a row and a number, for example A-12-7.
CREATE TABLE seat (
    id BIGINT PRIMARY KEY,
    section TEXT NOT NULL,
    row_num INTEGER NOT NULL,
    seat_num INTEGER NOT NULL,
    venue_id INTEGER NOT NULL,
    FOREIGN KEY (venue_id) REFERENCES venue(id)
);
