package com.school.inventory.controller;

import com.school.inventory.entity.Item;
import com.school.inventory.repository.ItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/inventory")
@RequiredArgsConstructor
public class ItemController {
    private final ItemRepository repository;
    
    @GetMapping
    public ResponseEntity<List<Item>> getAll() {
        return ResponseEntity.ok(repository.findAll());
    }
    
    @PostMapping
    public ResponseEntity<Item> create(@RequestBody Item item) {
        return ResponseEntity.ok(repository.save(item));
    }
}
