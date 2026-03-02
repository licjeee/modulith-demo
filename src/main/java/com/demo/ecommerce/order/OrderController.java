package com.demo.ecommerce.order;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/orders")
class OrderController {

    private final OrderManagement management;

    OrderController(OrderManagement management) {
        this.management = management;
    }

    @PostMapping
    public ResponseEntity<Order> place(@RequestBody OrderRequest body) {
        return ResponseEntity.ok(management.complete(body.productId(), body.quantity()));
    }

    @GetMapping
    public Iterable<Order> list() {
        return management.findAll();
    }
}
