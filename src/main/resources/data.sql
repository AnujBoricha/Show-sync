-- Movies
INSERT INTO movie (title, language, genre, duration) VALUES
                                                         ('Inception', 'English', 'Sci-Fi', 148),
                                                         ('Dangal', 'Hindi', 'Drama', 161),
                                                         ('Avengers: Endgame', 'English', 'Action', 181);

-- Cinemas
INSERT INTO cinema (name, city, address) VALUES
                                             ('PVR Forum', 'Bengaluru', 'Forum Mall, Koramangala'),
                                             ('INOX Garuda', 'Bengaluru', 'Garuda Mall, MG Road');

-- Halls
INSERT INTO hall (hall_name, total_seats, cinema_id) VALUES
                                                         ('Screen 1', 50, 1),
                                                         ('Screen 2', 75, 1),
                                                         ('Screen 1', 100, 2);

-- Shows
INSERT INTO shows (movie_id, hall_id, start_time, end_time, price) VALUES
                                                                      (1, 1, '2025-09-17 10:00:00', '2025-09-17 12:30:00', 350),
                                                                      (2, 2, '2025-09-17 14:00:00', '2025-09-17 16:45:00', 250),
                                                                      (3, 3, '2025-09-17 18:00:00', '2025-09-17 21:00:00', 450);

-- Seats for Hall 1 (demo subset)
INSERT INTO seat (seat_number, seat_type, hall_id) VALUES
                                                       ('A1', 'REGULAR', 1),
                                                       ('A2', 'REGULAR', 1),
                                                       ('A3', 'REGULAR', 1),
                                                       ('B1', 'REGULAR', 1),
                                                       ('B2', 'REGULAR', 1);

-- Seats for Hall 2 (demo subset)
INSERT INTO seat (seat_number, seat_type, hall_id) VALUES
                                                       ('A1', 'REGULAR', 2),
                                                       ('A2', 'PREMIUM', 2),
                                                       ('B1', 'REGULAR', 2);

-- Seats for Hall 3 (demo subset)
INSERT INTO seat (seat_number, seat_type, hall_id) VALUES
                                                       ('A1', 'REGULAR', 3),
                                                       ('A2', 'VIP', 3);
