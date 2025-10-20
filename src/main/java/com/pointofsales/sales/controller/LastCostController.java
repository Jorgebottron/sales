//package com.pointofsales.sales.controller;
//
//import com.pointofsales.sales.model.LastCost;
//import com.pointofsales.sales.service.LastCostService;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/last-costs")
//public class LastCostController {
//    private final LastCostService lastCostService;
//
//    public LastCostController(LastCostService lastCostService) {
//        this.lastCostService = lastCostService;
//    }
//
//    @GetMapping("/product/{productId}")
//    public List<LastCost> getByProduct(@PathVariable Integer productId) {
//        return lastCostService.getLastCostsByProduct(productId);
//    }
//
//    @PostMapping
//    public LastCost create(@RequestBody LastCost lastCost) {
//        return lastCostService.saveLastCost(lastCost);
//    }
//}
//
