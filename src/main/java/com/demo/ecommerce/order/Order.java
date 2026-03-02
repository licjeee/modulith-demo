package com.demo.ecommerce.order;

import jakarta.persistence.Embeddable;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import org.jmolecules.ddd.types.AggregateRoot;
import org.jmolecules.ddd.types.Identifier;

import java.util.UUID;

@Entity
@Table(name = "orders")
public class Order implements AggregateRoot<Order, Order.OrderIdentifier> {

    @EmbeddedId
    private OrderIdentifier id = new OrderIdentifier(UUID.randomUUID());

    private Long productId;
    private int quantity;

    protected Order() {}

    public Order(Long productId, int quantity) {
        this.productId = productId;
        this.quantity = quantity;
    }

    @Override
    public OrderIdentifier getId() {
        return id;
    }

    public Long getProductId() {
        return productId;
    }

    public int getQuantity() {
        return quantity;
    }

    @Embeddable
    public record OrderIdentifier(UUID id) implements Identifier {}
}
