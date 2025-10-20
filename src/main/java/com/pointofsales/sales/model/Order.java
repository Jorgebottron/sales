//package com.pointofsales.sales.model;
//
//import jakarta.persistence.*;
//
//import java.time.LocalDate;
//import java.util.List;
//
//@Entity
//@Table(name = "Order")
//public class Order {
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Integer idOrder;
//
//    private LocalDate date;
//
//    @Column(length = 50)
//    private String shippingAddress;
//
//    private Boolean canceled;
//
//    @ManyToOne
//    @JoinColumn(name = "idClient")
//    private Client client;
//
//    @OneToMany(mappedBy = "order")
//    private List<SaleByProduct> sales;
//
//    //Constructors
//    public Order(Integer idOrder, LocalDate date, String shippingAddress, Boolean canceled, Client client, List<SaleByProduct> sales) {
//        this.idOrder = idOrder;
//        this.date = date;
//        this.shippingAddress = shippingAddress;
//        this.canceled = canceled;
//        this.client = client;
//        this.sales = sales;
//    }
//
//    //Getters
//    public Integer getIdOrder() {
//        return idOrder;
//    }
//
//    public LocalDate getDate() {
//        return date;
//    }
//
//    public String getShippingAddress() {
//        return shippingAddress;
//    }
//
//    public Boolean getCanceled() {
//        return canceled;
//    }
//
//    public Client getClient() {
//        return client;
//    }
//
//    public List<SaleByProduct> getSales() {
//        return sales;
//    }
//
//    //Setters
//    public void setIdOrder(Integer idOrder) {
//        this.idOrder = idOrder;
//    }
//
//    public void setDate(LocalDate date) {
//        this.date = date;
//    }
//
//    public void setShippingAddress(String shippingAddress) {
//        this.shippingAddress = shippingAddress;
//    }
//
//    public void setCanceled(Boolean canceled) {
//        this.canceled = canceled;
//    }
//
//    public void setClient(Client client) {
//        this.client = client;
//    }
//
//    public void setSales(List<SaleByProduct> sales) {
//        this.sales = sales;
//    }
//}
//
