package com.ramya.paymentrisk.payment;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "payments")
public class Payment {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false) private String customerId;
    @Column(nullable = false, precision = 19, scale = 2) private BigDecimal amount;
    @Column(nullable = false) private String currency;
    @Column(nullable = false) private String status;
    @Column(nullable = false) private String riskDecision;
    @Column(nullable = false) private Instant createdAt;

    protected Payment() {}

    public Payment(String customerId, BigDecimal amount, String currency,
                   String status, String riskDecision, Instant createdAt) {
        this.customerId = customerId;
        this.amount = amount;
        this.currency = currency;
        this.status = status;
        this.riskDecision = riskDecision;
        this.createdAt = createdAt;
    }

    public Long getId() { return id; }
    public String getCustomerId() { return customerId; }
    public BigDecimal getAmount() { return amount; }
    public String getCurrency() { return currency; }
    public String getStatus() { return status; }
    public String getRiskDecision() { return riskDecision; }
    public Instant getCreatedAt() { return createdAt; }
}
