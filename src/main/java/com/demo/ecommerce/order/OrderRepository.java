package com.demo.ecommerce.order;

import org.springframework.data.repository.CrudRepository;

interface OrderRepository extends CrudRepository<Order, Order.OrderIdentifier> {}
