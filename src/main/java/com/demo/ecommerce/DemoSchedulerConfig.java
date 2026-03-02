package com.demo.ecommerce;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.modulith.events.IncompleteEventPublications;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;

import java.time.Duration;

@Profile("demo")
@Configuration
@EnableScheduling
class DemoSchedulerConfig {

    private static final Logger LOG = LoggerFactory.getLogger(DemoSchedulerConfig.class);

    private final IncompleteEventPublications incompletePublications;

    DemoSchedulerConfig(IncompleteEventPublications incompletePublications) {
        this.incompletePublications = incompletePublications;
    }

    //@Scheduled(fixedDelay = 50_000)
    void replayIncompletePublications() {
        LOG.info("[DEMO] Checking for incomplete event publications to replay…");
        incompletePublications.resubmitIncompletePublicationsOlderThan(Duration.ZERO);
    }
}
