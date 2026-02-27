package com.demo.ecommerce.notification;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties("ecommerce.notification")
record NotificationSettings(String channel) {}
