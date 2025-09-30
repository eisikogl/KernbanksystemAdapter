package com.example.vladapter;

import com.example.vladapter.entity.Contract;
import com.example.vladapter.service.ArbeitgeberZahlungService;
import com.example.vladapter.service.ContractService;
import com.example.vladapter.service.CustomerService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.math.BigDecimal;

@SpringBootApplication
public class VladapterApplication
{
	public static void main(String[] args)
    {
        ApplicationContext context = SpringApplication.run(VladapterApplication.class, args);

        CustomerService customerService = context.getBean(CustomerService.class);
        ContractService contractService = context.getBean(ContractService.class);
        ArbeitgeberZahlungService arbeitgeberZahlungService = context.getBean(ArbeitgeberZahlungService.class);

        BigDecimal betrag = new BigDecimal("25.29");


        customerService.createCustomer(678L,"Tommmy");
        customerService.createCustomer(678L,"Tommmy");
        Contract contract = new Contract();
        Contract contract2 = new Contract();
        contractService.assignContractToCustomerAndCreate(6L,contract2,"Melon");
        customerService.createCustomer(6L,"Melon");
        contractService.assignContractToCustomerAndCreate(678L,contract,"");
        arbeitgeberZahlungService.newPayment(betrag,"PUR02",contract.getvertragsNr());
        arbeitgeberZahlungService.newPayment(betrag,"PUR02",contract.getvertragsNr());
        arbeitgeberZahlungService.newPayment(betrag,"PUR03",contract2.getvertragsNr());









    }
}
