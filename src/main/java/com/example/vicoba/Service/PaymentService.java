package com.example.vicoba.Service;

import com.example.vicoba.Entity.Payment;
import com.example.vicoba.Repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    public Payment createPayment(Payment payment) {

        payment.setPaymentDate(LocalDate.now());

        return paymentRepository.save(payment);
    }

    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }

    public List<Payment> getByLoan(Long loanId) {
        return paymentRepository.findByLoanId(loanId);
    }
}