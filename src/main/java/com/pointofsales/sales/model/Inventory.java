//package com.pointofsales.sales.model;
//
//import jakarta.persistence.*;
//
//@Entity
//@Table(name = "Inventory")
//public class Inventory {
//    @Id
//    private Integer idProduct;
//
//    private Integer quantity;
//
//    @OneToOne
//    @MapsId
//    @JoinColumn(name = "idProduct", referencedColumnName = "idProduct")
//    private Product product;
//
//    //Constructors
//    public Inventory(Integer idProduct, Integer quantity, Product product) {
//        this.idProduct = idProduct;
//        this.quantity = quantity;
//        this.product = product;
//    }
//
//    //Getters
//    public Integer getIdProduct() {
//        return idProduct;
//    }
//
//    public Integer getQuantity() {
//        return quantity;
//    }
//
//    public Product getProduct() {
//        return product;
//    }
//
//    //Setters
//    public void setIdProduct(Integer idProduct) {
//        this.idProduct = idProduct;
//    }
//
//    public void setQuantity(Integer quantity) {
//        this.quantity = quantity;
//    }
//
//    public void setProduct(Product product) {
//        this.product = product;
//    }
//}
//
