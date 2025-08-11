package org.tronsoftech.Hotel.Billing.Web.App.Model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "customer_master")
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int customerId;
    @Column(nullable = false)
    private String customerName;
    @Column(nullable = false)
    private long contact;
    @Column(nullable = true)
    private String address;
    @Column(nullable = false)
    private LocalDateTime createdOn;

    public Customer() {
    }

    public Customer(int customerId, String customerName, long contact, String address, LocalDateTime createdOn) {
        this.customerId = customerId;
        this.customerName = customerName;
        this.contact = contact;
        this.address = address;
        this.createdOn = createdOn;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public long getContact() {
        return contact;
    }

    public void setContact(long contact) {
        this.contact = contact;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public LocalDateTime getCreatedOn() {
        return createdOn;
    }

    public void setCreatedOn(LocalDateTime createdOn) {
        this.createdOn = createdOn;
    }
}
