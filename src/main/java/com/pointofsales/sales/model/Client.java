//package com.pointofsales.sales.model;
//
//import jakarta.persistence.*;
//
//import java.util.List;
//
//@Entity
//@Table(name = "Client")
//public class Client {
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Integer idClient;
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
//    @OneToMany(mappedBy = "client")
//    private List<Order> orders;
//
//    //Constructors
//    public Client(Integer idClient, String name, String address, String phone, String email, List<Order> orders) {
//        this.idClient = idClient;
//        this.name = name;
//        this.address = address;
//        this.phone = phone;
//        this.email = email;
//        this.orders = orders;
//    }
//
//    //Getters
//    public Integer getIdClient() {
//        return idClient;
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
//    public List<Order> getOrders() {
//        return orders;
//    }
//
//    //Setters
//
//    public void setIdClient(Integer idClient) {
//        this.idClient = idClient;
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
//    public void setOrders(List<Order> orders) {
//        this.orders = orders;
//    }
//}
//
