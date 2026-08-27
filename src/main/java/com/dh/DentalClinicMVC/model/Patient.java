package com.dh.DentalClinicMVC.model;

import java.time.LocalDate;

public class Patient {
    private Integer id;
    private String name;
    private String lastName;
    private String cardTdentity;
    private LocalDate admissionOfDate;
    private Address address;

    public Patient(Integer id, String name, String lastName, String cardTdentity, LocalDate admissionOfDate, Address address) {
        this.id = id;
        this.name = name;
        this.lastName = lastName;
        this.cardTdentity = cardTdentity;
        this.admissionOfDate = admissionOfDate;
        this.address = address;
    }

    public Patient(String name, String lastName, String cardTdentity, LocalDate admissionOfDate, Address address) {
        this.name = name;
        this.lastName = lastName;
        this.cardTdentity = cardTdentity;
        this.admissionOfDate = admissionOfDate;
        this.address = address;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getCardTdentity() {
        return cardTdentity;
    }

    public void setCardTdentity(String cardTdentity) {
        this.cardTdentity = cardTdentity;
    }

    public LocalDate getAdmissionOfDate() {
        return admissionOfDate;
    }

    public void setAdmissionOfDate(LocalDate admissionOfDate) {
        this.admissionOfDate = admissionOfDate;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }
}
