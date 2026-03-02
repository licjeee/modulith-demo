package com.demo.ecommerce.order;

import org.jmolecules.event.types.DomainEvent;

/**
 * Domain event published when an order is completed.
 * This is the inter-module contract: both inventory and notification modules
 * listen to this event without knowing about each other.
 */
public record OrderCompleted(Order.OrderIdentifier orderId, Long productId, int quantity) implements DomainEvent {}
