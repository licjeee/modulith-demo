package com.demo.ecommerce.order.internal;

import org.springframework.stereotype.Component;

/**
 * Internal order component — package-private to the order module's internal subpackage.
 * Other modules cannot access this class directly (enforced by Spring Modulith).
 */
@Component
public class OrderInternal {}
