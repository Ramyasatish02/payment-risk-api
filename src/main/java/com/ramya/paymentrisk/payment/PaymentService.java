package com.ramya.paymentrisk.payment;

import org.springframework.stereotype.Service;
import java.time.Instant;
import java.util.List;

@Service
public class PaymentService {
    private final PaymentRepository repository;
    private final RiskService riskService;

    public PaymentService(PaymentRepository repository, RiskService riskService) {
        this.repository = repository;
        this.riskService = riskService;
    }

    public Payment create(PaymentRequest request) {
        String risk = riskService.assess(request.amount());
        String status = risk.equals("REVIEW") ? "HELD" : "ACCEPTED";
        return repository.save(new Payment(
            request.customerId(), request.amount(), request.currency(),
            status, risk, Instant.now()
        ));
    }

    public List<Payment> recent() {
        return repository.findTop20ByOrderByCreatedAtDesc();
    }
}
