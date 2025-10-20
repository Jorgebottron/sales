package com.pointofsales.sales.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.util.List;

@Entity
@Table(name = "Category")
public class Category {

    @Id
    @NotNull
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idCategory")
    private Integer idCategory;

    @Column(nullable = false, length = 20, name = "categoryType")
    private String categoryType;

//    @OneToMany(mappedBy = "category")
//    private List<Product> products;

    //Constructors
//    public Category(Integer idCategory, String categoryType, List<Product> products) {
//        this.idCategory = idCategory;
//        this.categoryType = categoryType;
//        this.products = products;
//    }

    public Category() {

    }

    public Category(Integer idCategory, String categoryType) {
        this.idCategory = idCategory;
        this.categoryType = categoryType;

    }

    //Getters
    public Integer getIdCategory() {
        return idCategory;
    }

    public String getCategoryType() {
        return categoryType;
    }

    //Setters
    public void setIdCategory(Integer idCategory) {
        this.idCategory = idCategory;
    }

    public void setCategoryType(String categoryType) {
        this.categoryType = categoryType;
    }


}

