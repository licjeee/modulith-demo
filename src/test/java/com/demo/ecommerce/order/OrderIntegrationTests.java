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
        var order = new Order();

        scenario.stimulate(() -> orders.complete(order))
                .andWaitForEventOfType(OrderCompleted.class)
                .matchingMappedValue(OrderCompleted::orderId, order.getId())
                .toArrive();
    }
}
