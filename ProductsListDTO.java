package org.tronsoftech.Hotel.Billing.Web.App.Model;

public class ProductsListDTO {
    private Product product;
    private int quantity;

    public ProductsListDTO(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

   public ProductsListDTO(){
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
