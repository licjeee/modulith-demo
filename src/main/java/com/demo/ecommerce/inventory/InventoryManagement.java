package com.demo.ecommerce.inventory;

import com.demo.ecommerce.inventory.persistence.InventoryItem;
import com.demo.ecommerce.inventory.persistence.InventoryItemRepository;
import com.demo.ecommerce.order.OrderCompleted;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.modulith.events.ApplicationModuleListener;
import org.springframework.stereotype.Service;

@Service
class InventoryManagement {

    private static final Logger LOG = LoggerFactory.getLogger(InventoryManagement.class);

    //private final com.demo.ecommerce.order.internal.OrderInternal secret = new OrderInternal();

    private final InventoryInternal dependency;
    private final InventoryItemRepository items;

    InventoryManagement(InventoryInternal dependency, InventoryItemRepository items) {
        this.dependency = dependency;
        this.items = items;
    }

    @ApplicationModuleListener
    void on(OrderCompleted event) {
        LOG.info("[INVENTORY] Reducing stock for order {}.", event.orderId());
        items.findById(event.productId()).ifPresent(item -> {
            item.reduceStock(event.quantity());
            items.save(item);
            LOG.info("[INVENTORY] Stock updated — {} remaining for product {}.", item.getStock(), event.productId());
        });
    }
}
