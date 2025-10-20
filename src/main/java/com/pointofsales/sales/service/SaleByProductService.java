//package com.pointofsales.sales.service;
//
//import com.pointofsales.sales.model.SaleByProduct;
//import com.pointofsales.sales.repository.SaleByProductRepository;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//import java.util.stream.Collectors;
//
//@Service
//public class SaleByProductService {
//    private final SaleByProductRepository saleByProductRepository;
//
//    public SaleByProductService(SaleByProductRepository saleByProductRepository) {
//        this.saleByProductRepository = saleByProductRepository;
//    }
//
//    public List<SaleByProduct> getSalesByOrderId(Integer orderId) {
//        return saleByProductRepository.findAll()
//                .stream()
//                .filter(sbp -> sbp.getIdOrder().equals(orderId))
//                .collect(Collectors.toList());
//    }
//
//    public SaleByProduct saveSale(SaleByProduct sale) {
//        return saleByProductRepository.save(sale);
//    }
//}
//
