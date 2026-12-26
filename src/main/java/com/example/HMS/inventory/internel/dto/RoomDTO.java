package com.example.HMS.inventory.internel.dto;

import com.example.HMS.inventory.internel.model.RoomCategory;

public record RoomDTO(
        Long id,
        Long roomCategoryId,
        String roomNumber,
        Short floor,
        boolean active
) {
}
