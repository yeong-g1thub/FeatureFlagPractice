package com.springboot.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class FeatureFlagConfig {

    @Value("${feature.new-coupon}")
    private boolean newCoupon;

    @Value("${feature.dark-mode}")
    private boolean darkMode;

    @Value("${feature.new-payment}")
    private boolean newPayment;

    public boolean isNewCoupon() {
        return newCoupon;
    }

    public boolean isDarkMode() {
        return darkMode;
    }

    public boolean isNewPayment() {
        return newPayment;
    }
    
    @Value("${feature.coupon.allowed-users:}")
    private String allowedUsers;

    public boolean isCouponEnabledFor(String userId) {

        if (!newCoupon) {
            return false;
        }

        if (userId == null) {
            return false;
        }

        return java.util.Arrays.stream(allowedUsers.split(","))
                .map(String::trim)
                .anyMatch(userId::equals);
    }
    
}
