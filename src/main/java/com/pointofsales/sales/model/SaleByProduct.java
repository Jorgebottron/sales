//package com.pointofsales.sales.model;
//
//import jakarta.persistence.*;
//
//import java.time.LocalDate;
//
//@Entity
//@Table(name = "SaleByProduct")
//@IdClass(SaleByProductId.class)
//public class SaleByProduct {
//    @Id
//    private Integer idOrder;
//
//    @Id
//    private Integer idProduct;
//
//    private Integer quantity;
//    private Float price;
//    private LocalDate date;
//
//    @ManyToOne
//    @JoinColumn(name = "idOrder", insertable = false, updatable = false)
//    private Order order;
//
//    @ManyToOne
//    @JoinColumn(name = "idProduct", insertable = false, updatable = false)
//    private Product product;
//
//    //Constructors
//    public SaleByProduct(Integer idOrder, Integer idProduct, Integer quantity, Float price, LocalDate date, Order order, Product product) {
//        this.idOrder = idOrder;
//        this.idProduct = idProduct;
//        this.quantity = quantity;
//        this.price = price;
//        this.date = date;
//        this.order = order;
//        this.product = product;
//    }
//
//    //Getters
//    public Integer getIdOrder() {
//        return idOrder;
//    }
//
//    public Integer getIdProduct() {
//        return idProduct;
//    }
//
//    public Integer getQuantity() {
//        return quantity;
//    }
//
//    public Float getPrice() {
//        return price;
//    }
//
//    public LocalDate getDate() {
//        return date;
//    }
//
//    public Order getOrder() {
//        return order;
//    }
//
//    public Product getProduct() {
//        return product;
//    }
//
//    //Setters
//    public void setIdOrder(Integer idOrder) {
//        this.idOrder = idOrder;
//    }
//
//    public void setIdProduct(Integer idProduct) {
//        this.idProduct = idProduct;
//    }
//
//    public void setQuantity(Integer quantity) {
//        this.quantity = quantity;
//    }
//
//    public void setPrice(Float price) {
//        this.price = price;
//    }
//
//    public void setDate(LocalDate date) {
//        this.date = date;
//    }
//
//    public void setOrder(Order order) {
//        this.order = order;
//    }
//
//    public void setProduct(Product product) {
//        this.product = product;
//    }
//}
//
