package com.example.HMS.inventory.internal;

import com.example.HMS.TestcontainersConfiguration;
import com.example.HMS.inventory.internel.model.Room;
import com.example.HMS.inventory.internel.repo.RoomCategoryRepo;
import com.example.HMS.inventory.internel.repo.RoomRepo;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.context.annotation.Import;


import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;


@DataJpaTest
@Import(TestcontainersConfiguration.class)
public class RoomRepositoryTest {

    @Autowired
    RoomCategoryRepo categories;

    @Autowired
    RoomRepo rooms;

    @Test
    void seedDataIsLoaded() {
        assertThat(categories.count()).isEqualTo(3);
    }

    @Test
    void activeRoomsOfCategoryExcludeOutOfServiceRooms() {
        List<Room> list1 = rooms.findByCategoryIdAndActiveTrueOrderByRoomNumberAsc(categories.findByCode("STANDARD").getId());

        assertThat(list1).extracting(Room::getRoomNumber)
                .containsExactly("101", "102");
    }
}
