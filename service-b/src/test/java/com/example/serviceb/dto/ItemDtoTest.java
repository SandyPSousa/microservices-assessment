package com.example.serviceb.dto;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class ItemDtoTest {

    @Test
    void testDtoStructure() {
        ItemDto dto = new ItemDto();
        dto.setId(99L);
        dto.setName("Test Name");
        dto.setDescription("Test Desc");

        Assertions.assertEquals(99L, dto.getId());
        Assertions.assertEquals("Test Name", dto.getName());
        Assertions.assertEquals("Test Desc", dto.getDescription());
    }
}