package com.example.HMS.inventory.internel.repo;

import com.example.HMS.inventory.internel.model.RoomCategory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RoomCategoryRepo extends JpaRepository<RoomCategory, Long> {
    List<RoomCategory> findByActiveTrueOrderByName();

    RoomCategory findByCode(String code);
}
