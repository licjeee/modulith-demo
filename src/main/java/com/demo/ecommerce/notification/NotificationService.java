package com.demo.ecommerce.notification;

import com.demo.ecommerce.order.OrderCompleted;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.modulith.events.ApplicationModuleListener;
import org.springframework.stereotype.Service;

@Service
class NotificationService {

    private static final Logger LOG = LoggerFactory.getLogger(NotificationService.class);

    private final NotificationSettings settings;

    NotificationService(NotificationSettings settings) {
        this.settings = settings;
    }

    @ApplicationModuleListener
    void on(OrderCompleted event) throws InterruptedException {
        LOG.info("[NOTIFICATION] Sending confirmation for order {}.", event.orderId());
        Thread.sleep(300);
        LOG.info("[NOTIFICATION] Confirmation sent for order {}.", event.orderId());
    }
}
