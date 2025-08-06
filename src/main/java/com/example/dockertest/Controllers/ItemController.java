package com.example.dockertest.Controllers;

import com.example.dockertest.Models.Item;
import com.example.dockertest.Service.ItemService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/get")
public class ItemController {
    private ItemService itemService;

    public ItemController(ItemService itemService) {
        this.itemService = itemService;
    }

    @GetMapping("/{id}")
    public Optional<Item> getItem(@PathVariable int id) {
        return itemService.findById(id);
    }

    @GetMapping("/all")
    public List<Item> getAllItems() {
        return itemService.findAll();
    }

    @PostMapping("/create")
    public Item createItem(@RequestBody Item item) {
        return itemService.save(item);
    }
}
