package com.example.vladapter.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.vladapter.entity.Contract;

import java.util.List;

public interface ContractRepository extends JpaRepository<Contract, Long> {
    // Custom query methods can go here
    List<Contract> findByCustomer_KundenIdnr(Long kundenIdnr);

}
