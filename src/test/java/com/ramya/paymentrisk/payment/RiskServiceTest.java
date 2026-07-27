package com.ramya.paymentrisk.payment;

import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;

class RiskServiceTest {
    private final RiskService service = new RiskService();

    @Test
    void lowValuePaymentIsLowRisk() {
        assertEquals("LOW", service.assess(new BigDecimal("100")));
    }

    @Test
    void highValuePaymentRequiresReview() {
        assertEquals("REVIEW", service.assess(new BigDecimal("5001")));
    }
}
