package com.demo.ecommerce;

import org.springframework.context.annotation.Profile;
import org.springframework.modulith.events.IncompleteEventPublications;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Duration;

@Profile("demo")
@RestController
@RequestMapping("/api/demo")
class DemoReplayController {

    private final IncompleteEventPublications incompletePublications;

    DemoReplayController(IncompleteEventPublications incompletePublications) {
        this.incompletePublications = incompletePublications;
    }

    @PostMapping("/replay")
    void replay() {
        incompletePublications.resubmitIncompletePublicationsOlderThan(Duration.ZERO);
    }
}
