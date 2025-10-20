//package com.pointofsales.sales.service;
//
//import com.pointofsales.sales.model.Supplier;
//import com.pointofsales.sales.repository.SupplierRepository;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//
//@Service
//public class SupplierService {
//    private final SupplierRepository supplierRepository;
//
//    public SupplierService(SupplierRepository supplierRepository) {
//        this.supplierRepository = supplierRepository;
//    }
//
//    public List<Supplier> getAllSuppliers() {
//        return supplierRepository.findAll();
//    }
//
//    public Supplier getSupplierById(Integer id) {
//        return supplierRepository.findById(id).orElse(null);
//    }
//
//    public Supplier saveSupplier(Supplier supplier) {
//        return supplierRepository.save(supplier);
//    }
//
//    public void deleteSupplier(Integer id) {
//        supplierRepository.deleteById(id);
//    }
//}
//
