package com.example.HMS.inventory.internel.repo;

import com.example.HMS.inventory.internel.model.Room;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface RoomRepo extends JpaRepository<Room, Long> {
    List<Room> findByCategoryIdAndActiveTrueOrderByRoomNumberAsc(Long categoryId);

    Optional<Room> findByRoomNumber(String roomNumber);
}
