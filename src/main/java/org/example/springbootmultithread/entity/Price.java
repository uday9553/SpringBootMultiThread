package org.example.springbootmultithread.entity;

public class Price {

    private Long id;
    private Long productId;
    private double price;
    private String status;

    public Price(Long id, Long productId, double price, String status) {
        this.id = id;
        this.productId = productId;
        this.price = price;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
