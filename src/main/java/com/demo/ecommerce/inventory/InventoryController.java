package com.demo.ecommerce.inventory;

import com.demo.ecommerce.inventory.persistence.InventoryItem;
import com.demo.ecommerce.inventory.persistence.InventoryItemRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.StreamSupport;

@RestController
@RequestMapping("/api/inventory")
class InventoryController {

    private final InventoryItemRepository items;

    InventoryController(InventoryItemRepository items) {
        this.items = items;
    }

    @GetMapping
    public List<InventoryView> list() {
        return StreamSupport.stream(items.findAll().spliterator(), false)
                .map(item -> new InventoryView(item.getProductId(), item.getName(), item.getStock()))
                .toList();
    }
}
