//package com.pointofsales.sales.service;
//
//import com.pointofsales.sales.model.Order;
//import com.pointofsales.sales.repository.OrderRepository;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//
//@Service
//public class OrderService {
//    private final OrderRepository orderRepository;
//
//    public OrderService(OrderRepository orderRepository) {
//        this.orderRepository = orderRepository;
//    }
//
//    public List<Order> getAllOrders() {
//        return orderRepository.findAll();
//    }
//
//    public Order getOrderById(Integer id) {
//        return orderRepository.findById(id).orElse(null);
//    }
//
//    public Order saveOrder(Order order) {
//        return orderRepository.save(order);
//    }
//
//    public void cancelOrder(Integer id) {
//        Order order = getOrderById(id);
//        if (order != null) {
//            order.setCanceled(true);
//            orderRepository.save(order);
//        }
//    }
//}
//
