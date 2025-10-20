//package com.pointofsales.sales.controller;
//
//import com.pointofsales.sales.model.SaleByProduct;
//import com.pointofsales.sales.service.SaleByProductService;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/sales")
//public class SaleByProductController {
//    private final SaleByProductService saleByProductService;
//
//    public SaleByProductController(SaleByProductService saleByProductService) {
//        this.saleByProductService = saleByProductService;
//    }
//
//    @GetMapping("/order/{orderId}")
//    public List<SaleByProduct> getByOrder(@PathVariable Integer orderId) {
//        return saleByProductService.getSalesByOrderId(orderId);
//    }
//
//    @PostMapping
//    public SaleByProduct create(@RequestBody SaleByProduct sale) {
//        return saleByProductService.saveSale(sale);
//    }
//}
