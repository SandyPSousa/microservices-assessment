package com.example.servicea.service;


import com.example.servicea.model.Item;
import com.example.servicea.repository.ItemRepository;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.Optional;


@Service
public class ItemService {
    private final ItemRepository repository;


    public ItemService(ItemRepository repository) {
        this.repository = repository;
    }


    public Item create(Item item) {
        return repository.save(item);
    }


    public Optional<Item> findById(Long id) {
        return repository.findById(id);
    }


    public List<Item> findAll() {
        return repository.findAll();
    }


    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}
