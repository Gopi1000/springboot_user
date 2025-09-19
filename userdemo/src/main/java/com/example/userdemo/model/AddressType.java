package com.example.userdemo.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "AddressType")
public class AddressType {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "type_id")
    private Long addresstypeid;

    @Column(name = "address_type")
    private String type;

    @OneToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    @JoinColumn(name = "address_id")
    @JsonBackReference
    private Address address;

    // Constructors
    public AddressType() {}

    public AddressType(String type, Address address) {
        this.type = type;
        this.address = address;
    }

    // Getters and Setters
    public Long getAddresstypeid() { return addresstypeid; }
    public void setAddresstypeid(Long addresstypeid) { this.addresstypeid = addresstypeid; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public Address getAddress() { return address; }
    public void setAddress(Address address) { this.address = address; }
}
