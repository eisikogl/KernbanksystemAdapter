package com.example.vladapter.service;

import com.example.vladapter.entity.Contract;
import com.example.vladapter.entity.Customer;
import com.example.vladapter.repository.ContractRepository;
import com.example.vladapter.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ContractService
{
    private final ContractRepository contractRepository;
    private final CustomerRepository customerRepository;

    public ContractService(ContractRepository contractRepository, CustomerRepository customerRepository)
    {
        this.contractRepository = contractRepository;
        this.customerRepository = customerRepository;
    }

    public Contract saveContract(Contract contract)
    {
        return contractRepository.save(contract);
    }

    public Optional<Contract> getContractByID(Long vertragsNr)
    {
        return contractRepository.findById(vertragsNr);
    }

    public List<Contract> getAllContracts()
    {
        return contractRepository.findAll();
    }

    public void deleteContract(Long vertragsNr)
    {
        contractRepository.deleteById(vertragsNr);
    }

    public List<Contract> findByKundenIdnr(Long kundenIdnr)
    {
        return contractRepository.findByCustomer_KundenIdnr(kundenIdnr);
    }

    public Contract assignContractToCustomerAndCreate(Long kundenIdnr, Contract contractData,String Name)
    {
        Customer customer = customerRepository.findById(kundenIdnr).orElse(null);
        if(customer == null)
        {
            customer = new Customer(kundenIdnr,Name);
            customer = customerRepository.save(customer);
            System.out.println("Customer with ID: " + kundenIdnr +" was created ");
        }
        else
        {
            System.out.println("Customer "+customer.getKundenName()+" with ID: " + kundenIdnr);
        }

        // Associate contract with the customer
        contractData.setCustomer(customer);
        Contract savedContract = contractRepository.save(contractData);
        System.out.println("Contract was assigned with ID: " + savedContract.getvertragsNr());
        // Save contract
        return contractRepository.save(contractData);
    }

}
