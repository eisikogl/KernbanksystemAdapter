package com.example.vladapter.service;

import com.example.vladapter.entity.Customer;
import com.example.vladapter.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CustomerService
{
    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository)
    {
        this.customerRepository = customerRepository;
    }

    public Customer saveCustomer(Customer customer)
    {
        return customerRepository.save(customer);
    }

    public Optional<Customer> getCustomerByID(Long kundenIdnr)
    {
        return customerRepository.findById(kundenIdnr);
    }

    public List<Customer> getAllCustomers()
    {
        return customerRepository.findAll();
    }

    public void deleteCustomer(Long kundenIdnr)
    {
        customerRepository.deleteById(kundenIdnr);
    }

  public void createCustomer(Long kundenIdnr,String Name)
  {
    Customer customer = customerRepository.findById(kundenIdnr).orElse(null);
    if (customer == null)
    {
        customer = new Customer(kundenIdnr, Name);
        customerRepository.save(customer);
        System.out.println("Customer" + Name + " with ID: " + kundenIdnr + "was created");
    }
    else
    {
        System.out.println("Customer "+ Name +"with ID: " + kundenIdnr +" already exists");
    }

}

}
