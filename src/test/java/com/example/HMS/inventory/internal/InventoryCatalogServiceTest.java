package com.example.HMS.inventory.internal;

import com.example.HMS.TestcontainersConfiguration;
import com.example.HMS.inventory.api.CategoryNotFoundException;
import com.example.HMS.inventory.api.InventoryCatalog;
import com.example.HMS.inventory.internel.dto.RoomCategoryDTO;
import com.example.HMS.inventory.internel.model.RoomCategory;
import com.example.HMS.inventory.internel.services.InventoryCatalogServices;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.context.annotation.Import;

import java.util.List;
import java.util.Locale;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.AssertionsForInterfaceTypes.assertThat;

@DataJpaTest
@Import({TestcontainersConfiguration.class, InventoryCatalogServices.class})
public class InventoryCatalogServiceTest {
    @Autowired
    InventoryCatalog inventoryCatalog;

    //writing a test to see does it load the seeded categories
    @Test
    void getCategoryList(){
        List<RoomCategoryDTO> categoryList =  inventoryCatalog.listRoomCategories();

        assertThat(categoryList).isNotNull();
    }

    //writing a test to throw no category exception
    @Test
    void getCategoryById(){
        RoomCategoryDTO categoryDTO = inventoryCatalog.getRoomCategory(2L);
        assertThat(categoryDTO).isNotNull();
    }

    @Test
    void getRoomCategoryByIdThrowingErrorCheck(){
        assertThatThrownBy(() -> inventoryCatalog.getRoomCategory(105l))
                .isInstanceOf(CategoryNotFoundException.class)
                .hasMessage("Room category 105 not found");
    }
}
