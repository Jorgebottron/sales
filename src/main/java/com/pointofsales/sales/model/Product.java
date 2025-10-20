//package com.pointofsales.sales.model;
//
//import jakarta.persistence.*;
//
//import java.util.List;
//
//@Entity
//@Table(name = "Product")
//public class Product {
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Integer idProduct;
//
//    @Column(length = 20)
//    private String invoiceCode;
//
//    private Integer minQuantity;
//    private Integer maxQuantity;
//
//    @Column(nullable = false, length = 20)
//    private String name;
//
//    @Column(length = 100)
//    private String description;
//
//    @ManyToOne
//    @JoinColumn(name = "idCategory")
//    private Category category;
//
//    @OneToOne(mappedBy = "product")
//    private Inventory inventory;
//
//    @OneToMany(mappedBy = "product")
//    private List<PriceHistory> priceHistory;
//
//    @OneToMany(mappedBy = "product")
//    private List<LastCost> lastCosts;
//
//    @OneToMany(mappedBy = "product")
//    private List<SaleByProduct> sales;
//
//    //Constructors
//    public Product(Integer idProduct, String invoiceCode, Integer minQuantity,
//                   Integer maxQuantity, String name, String description, Category category,
//                   Inventory inventory, List<PriceHistory> priceHistory, List<LastCost> lastCosts,
//                   List<SaleByProduct> sales) {
//        this.idProduct = idProduct;
//        this.invoiceCode = invoiceCode;
//        this.minQuantity = minQuantity;
//        this.maxQuantity = maxQuantity;
//        this.name = name;
//        this.description = description;
//        this.category = category;
//        this.inventory = inventory;
//        this.priceHistory = priceHistory;
//        this.lastCosts = lastCosts;
//        this.sales = sales;
//    }
//
//    //Getters
//    public Integer getIdProduct() {
//        return idProduct;
//    }
//
//    public String getInvoiceCode() {
//        return invoiceCode;
//    }
//
//    public Integer getMinQuantity() {
//        return minQuantity;
//    }
//
//    public Integer getMaxQuantity() {
//        return maxQuantity;
//    }
//
//    public String getName() {
//        return name;
//    }
//
//    public String getDescription() {
//        return description;
//    }
//
//    public Category getCategory() {
//        return category;
//    }
//
//    public Inventory getInventory() {
//        return inventory;
//    }
//
//    public List<PriceHistory> getPriceHistory() {
//        return priceHistory;
//    }
//
//    public List<LastCost> getLastCosts() {
//        return lastCosts;
//    }
//
//    public List<SaleByProduct> getSales() {
//        return sales;
//    }
//
//    //Setters
//    public void setIdProduct(Integer idProduct) {
//        this.idProduct = idProduct;
//    }
//
//    public void setInvoiceCode(String invoiceCode) {
//        this.invoiceCode = invoiceCode;
//    }
//
//    public void setMinQuantity(Integer minQuantity) {
//        this.minQuantity = minQuantity;
//    }
//
//    public void setMaxQuantity(Integer maxQuantity) {
//        this.maxQuantity = maxQuantity;
//    }
//
//    public void setName(String name) {
//        this.name = name;
//    }
//
//    public void setDescription(String description) {
//        this.description = description;
//    }
//
//    public void setCategory(Category category) {
//        this.category = category;
//    }
//
//    public void setInventory(Inventory inventory) {
//        this.inventory = inventory;
//    }
//
//    public void setPriceHistory(List<PriceHistory> priceHistory) {
//        this.priceHistory = priceHistory;
//    }
//
//    public void setLastCosts(List<LastCost> lastCosts) {
//        this.lastCosts = lastCosts;
//    }
//
//    public void setSales(List<SaleByProduct> sales) {
//        this.sales = sales;
//    }
//}
//
