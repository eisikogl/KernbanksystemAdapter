package com.example.vladapter.service;

import com.example.vladapter.entity.Payments;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

import com.example.vladapter.repository.PaymentsRepository;

@Service
public class PaymentService {


    private final PaymentsRepository paymentsRepository;

    public PaymentService( PaymentsRepository paymentsRepository) {

        this.paymentsRepository = paymentsRepository;

    }

    public Payments savePayments(Payments payments) {
        return paymentsRepository.save(payments);
    }

    public Optional<Payments> getPaymentsByID(Long zahlungsId) {
        return paymentsRepository.findById(zahlungsId);
    }

    public List<Payments> getAllPayments() {
        return paymentsRepository.findAll();
    }

    public void deletePayments(Long zahlungsId) {
        paymentsRepository.deleteById(zahlungsId);
    }

    public List<Payments> findByVertragsNr(Long vertragsNr)
    {
        return paymentsRepository.findByContract_VertragsNr(vertragsNr);
    }



}
