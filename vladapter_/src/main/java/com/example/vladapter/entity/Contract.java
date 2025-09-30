package com.example.vladapter.entity;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;


@Entity
public class Contract {
    @Id //PK
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long vertragsNr;

    @ManyToOne()
    @JoinColumn(name = "kundenIdnr", nullable = false)
    private Customer customer;

    @OneToMany(mappedBy = "contract", cascade = CascadeType.ALL)
    private List<Payments> payments;

    private LocalDate vertragsdatum;
    private String vertragsart;
    private String status;
    private LocalDate kundigungsdatum;
    private LocalDate sperrfristEnde;
    @Enumerated(EnumType.ORDINAL)
    private Zahlungsfrequenz zahlungsfrequenz;

    @PrePersist
    protected void onCreate() {
        if (vertragsdatum == null)
        {
            vertragsdatum = LocalDate.now();
        }
        if (sperrfristEnde == null) {
            sperrfristEnde = LocalDate.now().plusYears(7);
        }
        if (status == null) {
            status = "Aktiv";
        }
    }

    public Contract()
    {
    }



    public Customer getCustomer()
    {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    //getter and setters
    public Long getvertragsNr()
    {
        return vertragsNr;
    }

    public void setvertragsNr(Long vertragsNr)
    {
        this.vertragsNr = vertragsNr;
    }

    public LocalDate getvertragsdatum()
    {
        return vertragsdatum;
    }

    public void setvertragsdatum(LocalDate vertragsdatum) {
        this.vertragsdatum = vertragsdatum;
    }

    public String getvertragsart()
    {
        return vertragsart;
    }

    public void setvertragsart(String vertragsart)
    {
        this.vertragsart = vertragsart;
    }

    public String getstatus()
    {
        return status;
    }

    public void setstatus(String status) {
        this.status = status;
    }


    public LocalDate getsperrfristEnde() {
        return sperrfristEnde;
    }

    public void setsperrfristEnde(LocalDate sperrfristEnde) {
        this.sperrfristEnde = sperrfristEnde;
    }

    public Zahlungsfrequenz getzahlungsfrequenz()
    {
        return zahlungsfrequenz;
    }

    public void setzahlungsfrequenz(Zahlungsfrequenz zahlungsfrequenz)
    {
        this.zahlungsfrequenz = zahlungsfrequenz;
    }

    public LocalDate getkundigungsdatum()
    {
        return kundigungsdatum;
    }
    public void setkundigungsdatum(LocalDate kundigungsdatum)
    {
        this.kundigungsdatum = kundigungsdatum;
    }
    //service functions


}

