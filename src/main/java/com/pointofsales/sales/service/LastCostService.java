//package com.pointofsales.sales.service;
//
//import com.pointofsales.sales.model.LastCost;
//import com.pointofsales.sales.repository.LastCostRepository;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//import java.util.stream.Collectors;
//
//@Service
//public class LastCostService {
//    private final LastCostRepository lastCostRepository;
//
//    public LastCostService(LastCostRepository lastCostRepository) {
//        this.lastCostRepository = lastCostRepository;
//    }
//
//    public List<LastCost> getLastCostsByProduct(Integer productId) {
//        return lastCostRepository.findAll()
//                .stream()
//                .filter(lc -> lc.getProduct().getIdProduct().equals(productId))
//                .collect(Collectors.toList());
//    }
//
//    public LastCost saveLastCost(LastCost lastCost) {
//        return lastCostRepository.save(lastCost);
//    }
//}
//
