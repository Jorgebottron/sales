//package com.pointofsales.sales.model;
//
//import jakarta.persistence.*;
//
//import java.time.LocalDate;
//
//@Entity
//@Table(name = "LastCost")
//public class LastCost {
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Integer idLastCost;
//
//    private Float price;
//    private LocalDate date;
//
//    @ManyToOne
//    @JoinColumn(name = "idProduct")
//    private Product product;
//
//    @ManyToOne
//    @JoinColumn(name = "idProvider")
//    private Supplier supplier;
//
//    //Constructors
//    public LastCost(Integer idLastCost, Float price, LocalDate date, Product product, Supplier supplier) {
//        this.idLastCost = idLastCost;
//        this.price = price;
//        this.date = date;
//        this.product = product;
//        this.supplier = supplier;
//    }
//
//    //Getters
//    public Integer getIdLastCost() {
//        return idLastCost;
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
//    public Product getProduct() {
//        return product;
//    }
//
//    public Supplier getSupplier() {
//        return supplier;
//    }
//
//    //Setters
//    public void setIdLastCost(Integer idLastCost) {
//        this.idLastCost = idLastCost;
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
//    public void setProduct(Product product) {
//        this.product = product;
//    }
//
//    public void setSupplier(Supplier supplier) {
//        this.supplier = supplier;
//    }
//}
