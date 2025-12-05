package com.example.servicea.service;


import com.example.servicea.model.Item;
import com.example.servicea.repository.ItemRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;


import java.util.List;
import java.util.Optional;


import static org.junit.jupiter.api.Assertions.*;


class ItemServiceTest {
    private final ItemRepository repository = Mockito.mock(ItemRepository.class);
    private final ItemService service = new ItemService(repository);


    @Test
    void createShouldReturnSavedItem() {
        Item item = new Item("A","B");
        Mockito.when(repository.save(item)).thenReturn(item);
        Item result = service.create(item);
        assertEquals("A", result.getName());
    }


    @Test
    void findByIdShouldReturnItemWhenPresent() {
        Item item = new Item("A","B");
        item.setId(1L);
        Mockito.when(repository.findById(1L)).thenReturn(Optional.of(item));
        Optional<Item> res = service.findById(1L);
        assertTrue(res.isPresent());
        assertEquals(1L, res.get().getId());
    }


    @Test
    void findAllShouldReturnList() {
        Mockito.when(repository.findAll()).thenReturn(List.of(new Item("X","Y")));
        assertFalse(service.findAll().isEmpty());
    }
}