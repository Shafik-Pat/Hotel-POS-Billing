package org.tronsoftech.Hotel.Billing.Web.App.Model;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "billcart_master")
public class BillCart {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int bilId;

    @ManyToOne
    @JoinColumn(name = "productId")
    private Product productId;

    @ManyToOne
    @JoinColumn(name = "billDetailsId")
    private BillDetails billDetailsId;

    public int quantity;

   public BillCart(){

    }

    public BillCart(int bilId, Product productId, BillDetails billDetailsId, int quantity) {
        this.bilId = bilId;
        this.productId = productId;
        this.billDetailsId = billDetailsId;
        this.quantity = quantity;
    }

    public int getBilId() {
        return bilId;
    }

    public void setBilId(int bilId) {
        this.bilId = bilId;
    }

    public Product getProductId() {
        return productId;
    }

    public void setProductId(Product productId) {
        this.productId = productId;
    }

    public BillDetails getBillDetailsId() {
        return billDetailsId;
    }

    public void setBillDetailsId(BillDetails billDetailsId) {
        this.billDetailsId = billDetailsId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
