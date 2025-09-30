package com.example.vladapter.repository;

import com.example.vladapter.entity.Payments;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface PaymentsRepository extends JpaRepository<Payments, Long> {
    List<Payments> findByContract_VertragsNr(Long vertragsNr);
    boolean existsByContract_VertragsNrAndZahlungsBetragAndZahlungsDatum(Long vertragsNr, BigDecimal amount, LocalDate paymentDate);

}

