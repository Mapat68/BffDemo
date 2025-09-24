package ru.netology.OrderDemo.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import ru.netology.OrderDemo.model.Order;
import ru.netology.OrderDemo.service.OrderService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping
    public List<Order> getAllOrder() {
        return orderService.getAllOrder();
    }

    @GetMapping("/{orderId}")
    public Optional<Order> getOrderById(@PathVariable int orderId) {
        Optional<Order> res = orderService.getOrderById(orderId);
        if (res.isPresent()) return res;
        return Optional.empty();
    }

    @GetMapping("/by-user/{userId}")
    public List<Order> getOrderByUserId(@PathVariable int userId) {
        return orderService.getOrderByUserId(userId);
    }
}
