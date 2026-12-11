
package com.springboot.service;

import org.springframework.stereotype.Service;

@Service
public class ABTestService {

    public String assignVariant(String userId) {

        if (userId == null || userId.isBlank()) {
            throw new IllegalArgumentException(
                "사용자 ID가 필요합니다."
            );
        }

        int hash = Math.floorMod(userId.hashCode(), 2);

        return hash == 0 ? "A" : "B";
    }

    public String getButtonText(String variant) {

        if ("A".equals(variant)) {
            return "쿠폰 받기";
        }

        return "지금 할인받기!";
    }
}
