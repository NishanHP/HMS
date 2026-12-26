package com.example.HMS.inventory.api;

import com.example.HMS.inventory.internel.dto.RoomCategoryDTO;
import com.example.HMS.inventory.internel.dto.RoomDTO;

import java.util.List;

public interface InventoryCatalog {
    List<RoomCategoryDTO> listRoomCategories();
    RoomCategoryDTO getRoomCategory(Long id);
    List<RoomDTO> listActiveRooms(Long categoryId);
}
