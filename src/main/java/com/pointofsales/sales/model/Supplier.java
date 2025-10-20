//package com.pointofsales.sales.model;
//
//import jakarta.persistence.*;
//
//import java.util.List;
//
//@Entity
//@Table(name = "Supplier")
//public class Supplier {
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Integer idSupplier;
//
//    @Column(nullable = false, length = 50)
//    private String name;
//
//    @Column(length = 50)
//    private String address;
//
//    @Column(length = 15)
//    private String phone;
//
//    @Column(length = 50)
//    private String email;
//
//    @OneToMany(mappedBy = "supplier")
//    private List<LastCost> lastCosts;
//
//    //Constructors
//    public Supplier(Integer idSupplier, String name, String address, String phone, String email, List<LastCost> lastCosts) {
//        this.idSupplier = idSupplier;
//        this.name = name;
//        this.address = address;
//        this.phone = phone;
//        this.email = email;
//        this.lastCosts = lastCosts;
//    }
//
//    //Getters
//    public Integer getIdSupplier() {
//        return idSupplier;
//    }
//
//    public String getName() {
//        return name;
//    }
//
//    public String getAddress() {
//        return address;
//    }
//
//    public String getPhone() {
//        return phone;
//    }
//
//    public String getEmail() {
//        return email;
//    }
//
//    public List<LastCost> getLastCosts() {
//        return lastCosts;
//    }
//
//    //Setters
//    public void setIdSupplier(Integer idSupplier) {
//        this.idSupplier = idSupplier;
//    }
//
//    public void setName(String name) {
//        this.name = name;
//    }
//
//    public void setAddress(String address) {
//        this.address = address;
//    }
//
//    public void setPhone(String phone) {
//        this.phone = phone;
//    }
//
//    public void setEmail(String email) {
//        this.email = email;
//    }
//
//    public void setLastCosts(List<LastCost> lastCosts) {
//        this.lastCosts = lastCosts;
//    }
//}
//
