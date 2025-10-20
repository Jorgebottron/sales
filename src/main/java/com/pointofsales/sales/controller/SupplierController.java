//package com.pointofsales.sales.controller;
//
//import com.pointofsales.sales.model.Supplier;
//import com.pointofsales.sales.service.SupplierService;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/suppliers")
//public class SupplierController {
//    private final SupplierService supplierService;
//
//    public SupplierController(SupplierService supplierService) {
//        this.supplierService = supplierService;
//    }
//
//    @GetMapping
//    public List<Supplier> getAll() {
//        return supplierService.getAllSuppliers();
//    }
//
//    @GetMapping("/{id}")
//    public Supplier getById(@PathVariable Integer id) {
//        return supplierService.getSupplierById(id);
//    }
//
//    @PostMapping
//    public Supplier create(@RequestBody Supplier supplier) {
//        return supplierService.saveSupplier(supplier);
//    }
//
//    @DeleteMapping("/{id}")
//    public void delete(@PathVariable Integer id) {
//        supplierService.deleteSupplier(id);
//    }
//}
//
