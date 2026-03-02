package com.demo.ecommerce.order;

import com.demo.ecommerce.order.internal.OrderInternal;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OrderManagement {

    private final ApplicationEventPublisher events;
    private final OrderInternal dependency;
    private final OrderRepository orders;

    OrderManagement(ApplicationEventPublisher events, OrderInternal dependency, OrderRepository orders) {
        this.events = events;
        this.dependency = dependency;
        this.orders = orders;
    }

    @Transactional
    public Order complete(Long productId, int quantity) {
        var order = orders.save(new Order(productId, quantity));
        events.publishEvent(new OrderCompleted(order.getId(), productId, quantity));
        return order;
    }

    public Iterable<Order> findAll() {
        return orders.findAll();
    }
}
