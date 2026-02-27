package com.demo.ecommerce.order;

import static org.assertj.core.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Import;
import org.springframework.modulith.events.ApplicationModuleListener;
import org.springframework.modulith.events.core.EventPublicationRegistry;
import org.springframework.modulith.test.ApplicationModuleTest;
import org.springframework.modulith.test.Scenario;
import org.springframework.test.annotation.DirtiesContext;

import com.demo.ecommerce.order.EventPublicationRegistryTests.FailingAsyncTransactionalEventListener;

@ApplicationModuleTest
@Import(FailingAsyncTransactionalEventListener.class)
@DirtiesContext
class EventPublicationRegistryTests {

    @Autowired OrderManagement orders;
    @Autowired EventPublicationRegistry registry;
    @Autowired FailingAsyncTransactionalEventListener listener;

    @Test
    void leavesPublicationIncompleteForFailingListener(Scenario scenario) throws Exception {

        var order = new Order();

        scenario.stimulate(() -> orders.complete(order))
                .andWaitForStateChange(listener::getEx)
                .andVerify(__ -> {
                    assertThat(registry.findIncompletePublications()).hasSize(1);
                });
    }

    static class FailingAsyncTransactionalEventListener {

        private Exception ex;

        Exception getEx() {
            return ex;
        }

        @ApplicationModuleListener
        void on(OrderCompleted event) {

            var exception = new IllegalStateException("¯\\_(ツ)_/¯");

            try {
                throw exception;
            } finally {
                this.ex = exception;
            }
        }
    }
}
