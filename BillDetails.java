package org.tronsoftech.Hotel.Billing.Web.App.Model;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "billdetails_master")
public class BillDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int billDetailsId;

    @Column(nullable = false)
    private double totalAmt;

    @Column(nullable = false)
    private double taxAmt;

    @Column(nullable = false)
    private double discount;

    @Column(nullable = false)
    private double serviceCharge;

    @ManyToOne
    @JoinColumn(name = "customerId")
    private Customer customer;

    @Column(nullable = false)
    private String paymentMode;


    @Column(nullable = false)
    private LocalDateTime generatedOn;

    public BillDetails() {
    }

    public BillDetails(int billDetailsId, double totalAmt, double taxAmt, double discount, double serviceCharge, Customer customer, String paymentMode, LocalDateTime generatedOn) {
        this.billDetailsId = billDetailsId;
        this.totalAmt = totalAmt;
        this.taxAmt = taxAmt;
        this.discount = discount;
        this.serviceCharge = serviceCharge;
        this.customer = customer;
        this.paymentMode = paymentMode;
        this.generatedOn = generatedOn;
    }

    public int getBillDetailsId() {
        return billDetailsId;
    }

    public void setBillDetailsId(int billDetailsId) {
        this.billDetailsId = billDetailsId;
    }

    public double getTotalAmt() {
        return totalAmt;
    }

    public void setTotalAmt(double totalAmt) {
        this.totalAmt = totalAmt;
    }

    public double getTaxAmt() {
        return taxAmt;
    }

    public void setTaxAmt(double taxAmt) {
        this.taxAmt = taxAmt;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public double getServiceCharge() {
        return serviceCharge;
    }

    public void setServiceCharge(double serviceCharge) {
        this.serviceCharge = serviceCharge;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public String getPaymentMode() {
        return paymentMode;
    }

    public void setPaymentMode(String paymentMode) {
        this.paymentMode = paymentMode;
    }

    public LocalDateTime getGeneratedOn() {
        return generatedOn;
    }

    public void setGeneratedOn(LocalDateTime generatedOn) {
        this.generatedOn = generatedOn;
    }
}
