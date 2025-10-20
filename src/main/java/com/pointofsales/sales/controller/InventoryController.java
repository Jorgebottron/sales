//package com.pointofsales.sales.controller;
//
//import com.pointofsales.sales.model.Inventory;
//import com.pointofsales.sales.service.InventoryService;
//import org.springframework.web.bind.annotation.*;
//
//@RestController
//@RequestMapping("/api/inventory")
//public class InventoryController {
//    private final InventoryService inventoryService;
//
//    public InventoryController(InventoryService inventoryService) {
//        this.inventoryService = inventoryService;
//    }
//
//    @GetMapping("/{productId}")
//    public Inventory getByProduct(@PathVariable Integer productId) {
//        return inventoryService.getInventoryByProductId(productId);
//    }
//
//    @PutMapping
//    public Inventory update(@RequestBody Inventory inventory) {
//        return inventoryService.updateInventory(inventory);
//    }
//}
//
