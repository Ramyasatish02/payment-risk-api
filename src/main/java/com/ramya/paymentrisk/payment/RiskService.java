package com.ramya.paymentrisk.payment;

import org.springframework.stereotype.Service;
import java.math.BigDecimal;

@Service
public class RiskService {
    public String assess(BigDecimal amount) {
        if (amount.compareTo(new BigDecimal("5000")) > 0) return "REVIEW";
        if (amount.compareTo(new BigDecimal("1000")) > 0) return "MONITOR";
        return "LOW";
    }
}
