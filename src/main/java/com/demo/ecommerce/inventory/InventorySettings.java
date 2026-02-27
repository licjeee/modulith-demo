package com.demo.ecommerce.inventory;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties("ecommerce.inventory")
record InventorySettings(int stockThreshold) {}
