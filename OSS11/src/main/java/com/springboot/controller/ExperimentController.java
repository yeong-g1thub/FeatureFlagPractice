
package com.springboot.controller;

import org.springframework.web.bind.annotation.*;

import com.springboot.service.ABTestService;
import com.springboot.service.EventLogger;

import java.util.Map;

@RestController
@RequestMapping("/experiment")
public class ExperimentController {

    private final ABTestService abTestService;
    private final EventLogger eventLogger;

    public ExperimentController(
            ABTestService abTestService,
            EventLogger eventLogger) {

        this.abTestService = abTestService;
        this.eventLogger = eventLogger;
    }

    @GetMapping("/{userId}")
    public Map<String, String> showExperiment(
            @PathVariable("userId") String userId) {

        String variant =
                abTestService.assignVariant(userId);

        String buttonText =
                abTestService.getButtonText(variant);

        eventLogger.log(userId, variant, "exposure");

        return Map.of(
            "userId", userId,
            "variant", variant,
            "buttonText", buttonText
        );
    }

    @PostMapping("/{userId}/click")
    public Map<String, String> clickButton(
            @PathVariable("userId") String userId) {

        String variant =
                abTestService.assignVariant(userId);

        eventLogger.log(userId, variant, "click");

        return Map.of(
            "userId", userId,
            "variant", variant,
            "event", "click recorded"
        );
    }
}
