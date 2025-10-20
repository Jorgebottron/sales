//package com.pointofsales.sales.controller;
//
//import com.pointofsales.sales.model.PriceHistory;
//import com.pointofsales.sales.service.PriceHistoryService;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/price-history")
//public class PriceHistoryController {
//    private final PriceHistoryService priceHistoryService;
//
//    public PriceHistoryController(PriceHistoryService priceHistoryService) {
//        this.priceHistoryService = priceHistoryService;
//    }
//
//    @GetMapping("/product/{productId}")
//    public List<PriceHistory> getByProduct(@PathVariable Integer productId) {
//        return priceHistoryService.getPriceHistoryByProduct(productId);
//    }
//
//    @PostMapping
//    public PriceHistory create(@RequestBody PriceHistory priceHistory) {
//        return priceHistoryService.savePriceHistory(priceHistory);
//    }
//}
