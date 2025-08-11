package org.tronsoftech.Hotel.Billing.Web.App.Model;

import jakarta.persistence.Column;

import java.time.LocalDateTime;
import java.util.List;

public class BillDetailsDTO {

    private int billDetailsId;

    private double totalAmt;

    private double taxAmt;

    private double discount;

    private double serviceCharge;

    private int customer;

    private String paymentMode;

    private List<ProductsListDTO> productList;

    private LocalDateTime generatedOn;

    public BillDetailsDTO() {
    }

    public BillDetailsDTO(int billDetailsId, double totalAmt, double taxAmt, double discount, double serviceCharge, int customer, String paymentMode, List<ProductsListDTO> productList, LocalDateTime generatedOn) {
        this.billDetailsId = billDetailsId;
        this.totalAmt = totalAmt;
        this.taxAmt = taxAmt;
        this.discount = discount;
        this.serviceCharge = serviceCharge;
        this.customer = customer;
        this.paymentMode = paymentMode;
        this.productList = productList;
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

    public int getCustomer() {
        return customer;
    }

    public void setCustomer(int customer) {
        this.customer = customer;
    }

    public String getPaymentMode() {
        return paymentMode;
    }

    public void setPaymentMode(String paymentMode) {
        this.paymentMode = paymentMode;
    }

    public List<ProductsListDTO> getProductList() {
        return productList;
    }

    public void setProductList(List<ProductsListDTO> productList) {
        this.productList = productList;
    }

    public LocalDateTime getGeneratedOn() {
        return generatedOn;
    }

    public void setGeneratedOn(LocalDateTime generatedOn) {
        this.generatedOn = generatedOn;
    }
}
