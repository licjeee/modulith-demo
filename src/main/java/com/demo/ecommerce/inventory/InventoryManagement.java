package com.demo.ecommerce.inventory;

import com.demo.ecommerce.order.OrderCompleted;
import com.demo.ecommerce.order.internal.OrderInternal;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.modulith.events.ApplicationModuleListener;
import org.springframework.stereotype.Service;

@Service
class InventoryManagement {

    private static final Logger LOG = LoggerFactory.getLogger(InventoryManagement.class);

    //private final com.demo.ecommerce.order.internal.OrderInternal secret = new OrderInternal();

    private final InventoryInternal dependency;

    InventoryManagement(InventoryInternal dependency) {
        this.dependency = dependency;
    }

    @ApplicationModuleListener
    void on(OrderCompleted event) throws InterruptedException {
        LOG.info("[INVENTORY] Reducing stock for order {}.", event.orderId());
        Thread.sleep(500);
        LOG.info("[INVENTORY] Stock updated for order {}.", event.orderId());
    }
}
