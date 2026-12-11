
package com.springboot.controller;

import org.springframework.web.bind.annotation.*;

import com.springboot.config.FeatureFlagConfig;

import java.util.Map;

@RestController
@RequestMapping("/flags")
public class FeatureFlagController {

    private final FeatureFlagConfig flags;

    public FeatureFlagController(FeatureFlagConfig flags) {
        this.flags = flags;
    }

    @GetMapping
    public Map<String, Boolean> getFlags() {

        return Map.of(
            "NEW_COUPON", flags.isNewCoupon(),
            "DARK_MODE", flags.isDarkMode(),
            "NEW_PAYMENT", flags.isNewPayment()
        );
    }

    @GetMapping("/coupon/{userId}")
    public Map<String, Object> checkCoupon(
            @PathVariable("userId") String userId) {

        return Map.of(
            "userId", userId,
            "enabled", flags.isCouponEnabledFor(userId)
        );
    }
}
