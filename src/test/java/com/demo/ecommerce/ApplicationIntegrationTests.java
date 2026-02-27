package com.demo.ecommerce;

import com.demo.ecommerce.order.Order;
import com.demo.ecommerce.order.OrderManagement;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class ApplicationIntegrationTests {

    @Autowired OrderManagement orders;

    @Test
    void completesOrder() throws Exception {
        orders.complete(new Order());
        Thread.sleep(2000);
    }
}
