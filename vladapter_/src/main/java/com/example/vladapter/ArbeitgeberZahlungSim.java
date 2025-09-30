//package com.example.vladapter;
//
//import com.example.vladapter.repository.PaymentsRepository;
//import com.example.vladapter.service.ArbeitgeberZahlungService;
//import com.example.vladapter.service.ContractService;
//import com.example.vladapter.service.CustomerService;
//import com.example.vladapter.service.PaymentService;
//
//
//
//import java.math.BigDecimal;
//import java.util.Scanner;
//
//public class ArbeitgeberZahlungSim
//{
//    static CustomerService customerService = new CustomerService();
//    static ContractService contractService = new ContractService();
//    static PaymentService paymentService = new PaymentService();
//    static PaymentsRepository paymentsRepository = new PaymentsRepository();
//
//    static ArbeitgeberZahlungService service = new ArbeitgeberZahlungService(
//            customerService, contractService, paymentService, paymentsRepository);
//
//    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//
//        System.out.println("Willkommen bei Arbeitgeber Zahlungen Simulator");
//        System.out.println("Als Arbeitgeber müssen Sie nun Vermögensverte Leistungen Zahlen, Bitte überweisen!");
//        System.out.print("Eingabe: Betrag,Purposecode(PUR01,PUR02,PUR03), Name des Empfängers: ");
//
//        String input = scanner.nextLine();
//        // Assuming input format like "1000.50,PUR01,Max Mustermann"
//        String[] parts = input.split(",");
//        if (parts.length != 3) {
//            System.out.println("Ungültige Eingabe. Bitte Betrag, Purposecode und Empfängername angeben.");
//            return;
//        }
//
//        BigDecimal amount;
//
//        try
//        {
//            amount = new BigDecimal(parts[0].trim());
//        }
//        catch (NumberFormatException e)
//        {
//            System.out.println("Ungültiger Betrag.");
//            return;
//        }
//
//        String purposeCode = parts[1].trim();
//        String recipientName = parts[2].trim();
//
//        // Here you would call your service methods to check validity
//        if (!service.isPurposeCodeValid()) {
//            System.out.println("Purposecode ist ungültig.");
//            return;
//        }
//
//        System.out.println("Eingabe validiert. Betrag: " + amount + ", Purposecode: " + purposeCode + ", Empfänger: " + recipientName);
//    }
//
//}
