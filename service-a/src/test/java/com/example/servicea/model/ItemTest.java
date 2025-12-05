package com.example.servicea.model;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ItemTest {

    @Test
    public void testItemModel() {
        Item item = new Item("Notebook", "Gaming Laptop");

        Assertions.assertEquals("Notebook", item.getName());
        Assertions.assertEquals("Gaming Laptop", item.getDescription());

        item.setId(1L);
        item.setName("Macbook");
        item.setDescription("Pro");

        Assertions.assertEquals(1L, item.getId());
        Assertions.assertEquals("Macbook", item.getName());
        Assertions.assertEquals("Pro", item.getDescription());

        Item emptyItem = new Item();
        Assertions.assertNull(emptyItem.getName());
    }
}