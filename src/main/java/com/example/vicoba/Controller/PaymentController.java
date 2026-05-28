package com.example.vicoba.Controller;

import com.example.vicoba.Entity.Payment;
import com.example.vicoba.Service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    // CREATE PAYMENT
    @PostMapping
    public Payment createPayment(@RequestBody Payment payment) {
        return paymentService.createPayment(payment);
    }

    // GET ALL PAYMENTS
    @GetMapping
    public List<Payment> getAllPayments() {
        return paymentService.getAllPayments();
    }

    // GET BY LOAN
    @GetMapping("/loan/{loanId}")
    public List<Payment> getByLoan(@PathVariable Long loanId) {
        return paymentService.getByLoan(loanId);
    }
}