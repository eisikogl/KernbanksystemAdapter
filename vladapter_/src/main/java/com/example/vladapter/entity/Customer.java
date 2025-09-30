package com.example.vladapter.entity;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;

@Entity
public class Customer
{
    @Id
    private Long kundenIdnr;
    private String kundenName;
    private LocalDate kundenErstellungsdatum;

    @PrePersist
    protected void onCreate() {
        if (kundenErstellungsdatum == null) {
            kundenErstellungsdatum = LocalDate.now();
        }
    }

    public Customer()
    {
    }

    public Customer(Long kundenIdnr, String Name) {
        this.kundenIdnr = kundenIdnr;
        this.kundenName = Name;
    }


    // onetomany relationship customer to contracts

    @OneToMany(mappedBy = "customer", cascade = CascadeType.ALL)
    private List<Contract> contracts;

    //getters'nsetters

    public Long getKundenIdnr() {
        return kundenIdnr;
    }

    public void setKundenIdnr(Long kundenIdnr) {
        this.kundenIdnr = kundenIdnr;
    }

    public String getKundenName()
    {
        return kundenName;
    }

    public void setKundenName(String kundenName)
    {
        this.kundenName = kundenName;
    }

    public LocalDate getkundenErstellungsdatum()
    {
        return kundenErstellungsdatum;
    }

    public void setKundenErstellungsdatum(LocalDate kundenErstellungsdatum)
    {
        this.kundenErstellungsdatum = kundenErstellungsdatum;
    }



}
