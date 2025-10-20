//package com.pointofsales.sales.controller;
//
//import com.pointofsales.sales.model.Product;
//import com.pointofsales.sales.service.ProductService;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/products")
//public class ProductController {
//    private final ProductService productService;
//
//    public ProductController(ProductService productService) {
//        this.productService = productService;
//    }
//
//    @GetMapping
//    public List<Product> getAll() {
//        return productService.getAllProducts();
//    }
//
//    @GetMapping("/{id}")
//    public Product getById(@PathVariable Integer id) {
//        return productService.getProductById(id);
//    }
//
//    @PostMapping
//    public Product create(@RequestBody Product product) {
//        return productService.saveProduct(product);
//    }
//
//    @DeleteMapping("/{id}")
//    public void delete(@PathVariable Integer id) {
//        productService.deleteProduct(id);
//    }
//}
//
