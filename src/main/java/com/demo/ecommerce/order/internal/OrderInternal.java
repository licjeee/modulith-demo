package com.demo.ecommerce.order.internal;

import org.springframework.stereotype.Component;

/**
 * Internal order component — Java-public so OrderManagement (in the parent package) can use it,
 * but treated as module-private by Spring Modulith. Other modules cannot access this class
 * directly (enforced by ApplicationModules.verify()).
 */
@Component
public class OrderInternal {}
