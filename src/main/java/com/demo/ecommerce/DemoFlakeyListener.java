package com.demo.ecommerce;

import com.demo.ecommerce.order.OrderCompleted;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Profile;
import org.springframework.modulith.events.ApplicationModuleListener;
import org.springframework.stereotype.Component;

import java.util.concurrent.atomic.AtomicBoolean;

@Profile("demo")
@Component
class DemoFlakeyListener {

    private static final Logger LOG = LoggerFactory.getLogger(DemoFlakeyListener.class);

    private final AtomicBoolean alreadyFailed = new AtomicBoolean(false);

    @ApplicationModuleListener
    void on(OrderCompleted event) {
        if (alreadyFailed.compareAndSet(false, true)) {
            LOG.warn("[DEMO] Simulated failure for order {} — will succeed on replay.", event.orderId());
            throw new IllegalStateException("Simulated listener failure");
        }
        LOG.info("[DEMO] Replayed successfully for order {}.", event.orderId());
    }
}
