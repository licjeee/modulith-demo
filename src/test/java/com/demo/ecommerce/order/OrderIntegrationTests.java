package com.demo.ecommerce.order;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.modulith.test.ApplicationModuleTest;
import org.springframework.modulith.test.Scenario;

@ApplicationModuleTest
class OrderIntegrationTests {

    @Autowired
    OrderManagement orders;

    @Test
    void publishesOrderCompletion(Scenario scenario) {
        scenario.stimulate(() -> orders.complete(1L, 1))
                .andWaitForEventOfType(OrderCompleted.class)
                .matchingMappedValue(OrderCompleted::productId, 1L)
                .toArrive();
    }
}
