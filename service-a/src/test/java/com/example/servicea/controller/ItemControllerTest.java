package com.example.servicea.controller;


import com.example.servicea.model.Item;
import com.example.servicea.service.ItemService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.http.ResponseEntity;


import java.util.List;
import java.util.Optional;


import static org.junit.jupiter.api.Assertions.*;


class ItemControllerTest {
    private final ItemService service = Mockito.mock(ItemService.class);
    private final ItemController controller = new ItemController(service);


    @Test
    void getByIdShouldReturnNotFoundWhenMissing() {
        Mockito.when(service.findById(1L)).thenReturn(Optional.empty());
        ResponseEntity<?> res = controller.getById(1L);
        assertEquals(404, res.getStatusCodeValue());
    }


    @Test
    void createShouldReturnCreatedItem() {
        Item item = new Item("N","D");
        Mockito.when(service.create(item)).thenReturn(item);
        ResponseEntity<Item> res = controller.create(item);
        assertEquals(200, res.getStatusCodeValue());
        assertEquals("N", res.getBody().getName());
    }


    @Test
    void getAllShouldReturnList() {
        Mockito.when(service.findAll()).thenReturn(List.of(new Item("A","B")));
        ResponseEntity<List<Item>> res = controller.getAll();
        assertEquals(200, res.getStatusCodeValue());
        assertFalse(res.getBody().isEmpty());
    }
}