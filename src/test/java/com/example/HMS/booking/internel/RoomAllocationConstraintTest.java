package com.example.HMS.booking.internel;

import com.example.HMS.TestcontainersConfiguration;
import com.example.HMS.inventory.internel.model.Room;
import com.example.HMS.inventory.internel.model.RoomAllocation;
import com.example.HMS.inventory.internel.repo.RoomAllocationRepo;
import com.example.HMS.inventory.internel.repo.RoomRepo;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Import;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.jdbc.core.JdbcTemplate;

import java.time.LocalDate;
import java.util.UUID;

import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

@DataJpaTest
@Import(TestcontainersConfiguration.class)
public class RoomAllocationConstraintTest {

    @Autowired
    JdbcTemplate jdbcTemplate;

    @Autowired
    RoomRepo roomRepo;

    @Autowired
    RoomAllocationRepo roomAllocationRepo;

    private static final LocalDate JAN_10 = LocalDate.of(2027, 1, 10);
    private static final LocalDate JAN_11 = LocalDate.of(2027, 1, 11);
    private static final LocalDate JAN_12 = LocalDate.of(2027, 1, 12);
    private static final LocalDate JAN_13 = LocalDate.of(2027, 1, 13);
    private static final LocalDate JAN_14 = LocalDate.of(2027, 1, 14);

    @Test
    void overlappingAllocationForSameRoomIsRejected() {
        Room room = room("101");

        roomAllocationRepo.saveAndFlush(new RoomAllocation(newReservation(), room, JAN_10, JAN_12, null));

        assertThatThrownBy(() ->
                roomAllocationRepo.saveAndFlush(new RoomAllocation(newReservation(), room, JAN_11, JAN_13, null)))
                .isInstanceOf(DataIntegrityViolationException.class)
                .hasMessageContaining("no_double_booking");
    }

    private Room room(String number) {
        return roomRepo.findByRoomNumber(number).orElseThrow();
    }

    private UUID newReservation() {
        UUID userId = jdbcTemplate.queryForObject(
                "INSERT INTO users (iam_subject) VALUES (?) RETURNING id",
                UUID.class, "test- " + UUID.randomUUID()
        );

        return jdbcTemplate.queryForObject("""
                INSERT INTO reservations (user_id, check_in, check_out, room_count, status,
                                                          price_snapshot, total_amount, currency)
                                VALUES (?, ?, ?, 1, 'CONFIRMED', '{}'::jsonb, 0, 'USD')
                                RETURNING id
                """, UUID.class, userId, JAN_10, JAN_14);
    }

}
