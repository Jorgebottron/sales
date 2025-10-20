//package com.pointofsales.sales.model;
//
//import jakarta.persistence.*;
//
//import java.time.LocalDate;
//
//@Entity
//@Table(name = "PriceHistory")
//public class PriceHistory {
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Integer idPrice;
//
//    private Float price;
//    private LocalDate date;
//
//    @ManyToOne
//    @JoinColumn(name = "idProduct")
//    private Product product;
//
//    //Constructors
//    public PriceHistory(Integer idPrice, Float price, LocalDate date, Product product) {
//        this.idPrice = idPrice;
//        this.price = price;
//        this.date = date;
//        this.product = product;
//    }
//
//    //Getters
//    public Integer getIdPrice() {
//        return idPrice;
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
//    //Setters
//    public void setIdPrice(Integer idPrice) {
//        this.idPrice = idPrice;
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
//}
//
