package com.demo.ecommerce.inventory;

import com.demo.ecommerce.inventory.persistence.InventoryItem;
import com.demo.ecommerce.inventory.persistence.InventoryItemRepository;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
class InventoryDataInitializer {

    private final InventoryItemRepository items;

    InventoryDataInitializer(InventoryItemRepository items) {
        this.items = items;
    }

    @EventListener(ApplicationReadyEvent.class)
    @Transactional
    void initialize() {
        if (items.count() == 0) {
            items.save(new InventoryItem(1L, "Widget A", 100));
            items.save(new InventoryItem(2L, "Widget B", 50));
            items.save(new InventoryItem(3L, "Widget C", 25));
        }
    }
}
