//package com.pointofsales.sales.service;
//
//import com.pointofsales.sales.model.Inventory;
//import com.pointofsales.sales.repository.InventoryRepository;
//import org.springframework.stereotype.Service;
//
//@Service
//public class InventoryService {
//    private final InventoryRepository inventoryRepository;
//
//    public InventoryService(InventoryRepository inventoryRepository) {
//        this.inventoryRepository = inventoryRepository;
//    }
//
//    public Inventory getInventoryByProductId(Integer productId) {
//        return inventoryRepository.findById(productId).orElse(null);
//    }
//
//    public Inventory updateInventory(Inventory inventory) {
//        return inventoryRepository.save(inventory);
//    }
//}
//
