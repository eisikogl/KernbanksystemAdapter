package com.example.vladapter.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
public class Payments
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long zahlungsId;
    private String purposecode;
    private LocalDate zahlungsDatum;
    private BigDecimal zahlungsBetrag;

    @ManyToOne()
    @JoinColumn(name = "vertragsNr", nullable = false)
    private Contract contract;

    @PrePersist
    protected void onCreate()
    {
        if (zahlungsDatum == null)
        {
            zahlungsDatum = LocalDate.now();
        }
    }

    public Payments()
    {
    }

    public Payments(BigDecimal zahlungsBetrag ,String purposecode) {
        this.zahlungsBetrag = zahlungsBetrag;
        this.purposecode = purposecode;
    }

    //getters'nsetters

    public void setContract(Contract contract) {
        this.contract = contract;
    }

    public Contract getContract() {
        return contract;
    }


    public Long getZahlungsId() {
        return zahlungsId;
    }

    public void setZahlungsId(Long zahlungsId) {
        this.zahlungsId = zahlungsId;
    }

    public String getPurposecode()
    {
        return purposecode;
    }

    public void setPurposecode(String purposecode)
    {
        this.purposecode = purposecode;
    }

    public LocalDate getZahlungsDatum()
    {
        return zahlungsDatum;
    }

    public void setZahlungsDatum(LocalDate zahlungsDatum)
    {
        this.zahlungsDatum = zahlungsDatum;
    }

    public BigDecimal getZahlungsBetrag()
    {
        return zahlungsBetrag;
    }

    public void setZahlungsBetrag(BigDecimal zahlungsBetrag)
    {
        this.zahlungsBetrag = zahlungsBetrag;
    }



}
