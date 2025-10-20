//package com.pointofsales.sales.service;
//
//import com.pointofsales.sales.model.PriceHistory;
//import com.pointofsales.sales.repository.PriceHistoryRepository;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//import java.util.stream.Collectors;
//
//@Service
//public class PriceHistoryService {
//    private final PriceHistoryRepository priceHistoryRepository;
//
//    public PriceHistoryService(PriceHistoryRepository priceHistoryRepository) {
//        this.priceHistoryRepository = priceHistoryRepository;
//    }
//
//    public List<PriceHistory> getPriceHistoryByProduct(Integer productId) {
//        return priceHistoryRepository.findAll()
//                .stream()
//                .filter(ph -> ph.getProduct().getIdProduct().equals(productId))
//                .collect(Collectors.toList());
//    }
//
//    public PriceHistory savePriceHistory(PriceHistory priceHistory) {
//        return priceHistoryRepository.save(priceHistory);
//    }
//}
