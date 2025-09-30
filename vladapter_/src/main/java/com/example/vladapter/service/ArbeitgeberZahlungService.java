package com.example.vladapter.service;

import com.example.vladapter.entity.Contract;
import com.example.vladapter.entity.Payments;
import com.example.vladapter.repository.PaymentsRepository;
import org.springframework.stereotype.Service;



import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;


@Service
public class ArbeitgeberZahlungService
{

    private final CustomerService customerService;
    private final ContractService contractService;
    private final PaymentService paymentService;
    private final PaymentsRepository paymentsRepository;

    public ArbeitgeberZahlungService(CustomerService customerService, ContractService contractService, PaymentService paymentService, PaymentsRepository paymentsRepository) {
        this.customerService = customerService;
        this.contractService = contractService;
        this.paymentService = paymentService;
        this.paymentsRepository = paymentsRepository;
    }

    public boolean isPurposeCodeValid(String purposeCode) // could be implemented using a whitelist or parsing
    {
        return  "PUR01".equals(purposeCode) || "PUR02".equals(purposeCode) || "PUR03".equals(purposeCode);
    }

    public boolean CheckCustomerExistence(Long id) {
        return customerService.getCustomerByID(id).isPresent();
    }

    public boolean CheckContractExistence(Long id)
    {
        return contractService.getContractByID(id).isPresent();
    }

    public boolean isPaymentValid(Long contractId, BigDecimal amount, LocalDate paymentDate)
    {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0)
        {
            System.out.println("Invalid payment amount");
            return false;
        }
        boolean duplicateExists = paymentsRepository.existsByContract_VertragsNrAndZahlungsBetragAndZahlungsDatum
                (contractId,
                amount,
                paymentDate);

        if (duplicateExists) {
            System.out.println("Duplicate payment found");
            return false;
        }
        return true;
    }

    public boolean isSperrfristOver(Long contractId) {
        Optional<Contract> contractOptional = contractService.getContractByID(contractId);

        if (contractOptional.isEmpty()) {
            throw new IllegalArgumentException("Contract not found");
        }
        Contract contract = contractOptional.get();

        LocalDate sperrfristEnde = contract.getsperrfristEnde(); // assuming LocalDate

        if (sperrfristEnde == null) {
            throw new IllegalStateException("Sperrfrist end date not set for contract");
        }

        LocalDate today = LocalDate.now();


        return !today.isBefore(sperrfristEnde);
    }

    public void newPayment(BigDecimal amount, String purposecode,Long vertragsNr)
    {

        if (!isPurposeCodeValid(purposecode))
        {
            System.out.println("Purposecode ist ungültig.");
            return;
        }


        LocalDate paymentDate = LocalDate.now();
        if (!isPaymentValid(vertragsNr,amount,paymentDate)) {
            System.out.println("Ungültige oder doppelte Zahlung.");
            return;
        }


        if (!CheckContractExistence(vertragsNr)) {
            System.out.println("Vertrag existiert nicht.");
            return;
        }


        Payments payment = new Payments();
        payment.setZahlungsBetrag(amount);
        payment.setPurposecode(purposecode);
        //payment.setZahlungsDatum(paymentDate);


        Contract contract = contractService.getContractByID(vertragsNr).orElse(null);
        if (contract == null) {
            System.out.println("Vertrag mit Id: "+vertragsNr+"konnte nicht gefunden werden.");

            return;
        }
        payment.setContract(contract);

        paymentService.savePayments(payment);


        System.out.println("Zahlung erfolgreich angelegt.");
    }

}
