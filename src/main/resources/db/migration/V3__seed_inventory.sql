INSERT INTO room_categories (code, name, description, max_occupancy, base_price, currency) VALUES
                                                                                               ('STANDARD', 'Standard Room', 'Queen bed, city view', 2,  80.00, 'USD'),
                                                                                               ('DELUXE',   'Deluxe Room',   'King bed, sea view',   2, 140.00, 'USD'),
                                                                                               ('SUITE',    'Suite',         'Separate living area', 4, 260.00, 'USD');

INSERT INTO rooms (category_id, room_number, floor) VALUES
                                                        ((SELECT id FROM room_categories WHERE code = 'STANDARD'), '101', 1),
                                                        ((SELECT id FROM room_categories WHERE code = 'STANDARD'), '102', 1);

INSERT INTO room_adjacency (room_a, room_b) VALUES
    ((SELECT id FROM rooms WHERE room_number = '101'),
     (SELECT id FROM rooms WHERE room_number = '102'));