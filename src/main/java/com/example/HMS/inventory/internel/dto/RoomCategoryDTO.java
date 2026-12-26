package com.example.HMS.inventory.internel.dto;

import java.math.BigDecimal;

public record RoomCategoryDTO(
        Long id,
        String name,
        String code,
        String description,
        short maxOccupancy,
        BigDecimal price,
        String currency
) {
}
