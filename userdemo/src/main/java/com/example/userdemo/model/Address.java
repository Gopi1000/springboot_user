package com.example.userdemo.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "Address")
public class Address {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="address_id")
    private Long addressid;

    @Column(name="address1")
    private String address1;

    @Column(name="city")
    private String city;

    @Column(name="state")
    private String state;

    @ManyToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    @JoinColumn(name = "user_id")
    @JsonBackReference
    private UserModel user;

    @OneToOne(mappedBy = "address", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonManagedReference
    private AddressType addresstype;

    // Constructors
    public Address() {}

    public Address(String address1, String city, String state) {
        this.address1 = address1;
        this.city = city;
        this.state = state;
    }

    // Getters and Setters
    public Long getAddressid() { return addressid; }
    public void setAddressid(Long addressid) { this.addressid = addressid; }

    public String getAddress1() { return address1; }
    public void setAddress1(String address1) { this.address1 = address1; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getState() { return state; }
    public void setState(String state) { this.state = state; }

    public UserModel getUser() { return user; }
    public void setUser(UserModel user) { this.user = user; }

    public AddressType getAddresstype() { return addresstype; }
    public void setAddresstype(AddressType addresstype) { this.addresstype = addresstype; }
}
