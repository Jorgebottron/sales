//package com.pointofsales.sales.controller;
//
//import com.pointofsales.sales.model.Order;
//import com.pointofsales.sales.service.OrderService;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/orders")
//public class OrderController {
//    private final OrderService orderService;
//
//    public OrderController(OrderService orderService) {
//        this.orderService = orderService;
//    }
//
//    @GetMapping
//    public List<Order> getAll() {
//        return orderService.getAllOrders();
//    }
//
//    @GetMapping("/{id}")
//    public Order getById(@PathVariable Integer id) {
//        return orderService.getOrderById(id);
//    }
//
//    @PostMapping
//    public Order create(@RequestBody Order order) {
//        return orderService.saveOrder(order);
//    }
//
//    @PutMapping("/{id}/cancel")
//    public void cancel(@PathVariable Integer id) {
//        orderService.cancelOrder(id);
//    }
//}
//
