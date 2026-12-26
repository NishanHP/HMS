INSERT INTO rooms (category_id, room_number, floor, active) VALUES
                                                        ((SELECT id FROM room_categories WHERE code = 'STANDARD'), '103', 1, FALSE),
                                                        ((SELECT id FROM room_categories WHERE code = 'STANDARD'), '104', 1, FALSE);