package com.demo.ecommerce.order;

import org.jmolecules.ddd.types.AggregateRoot;
import org.jmolecules.ddd.types.Identifier;

import java.util.UUID;

public class Order implements AggregateRoot<Order, Order.OrderIdentifier> {

    private final OrderIdentifier id = new OrderIdentifier(UUID.randomUUID());

    @Override
    public OrderIdentifier getId() {
        return id;
    }

    public record OrderIdentifier(UUID id) implements Identifier {}
}
