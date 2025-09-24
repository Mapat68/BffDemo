package ru.netology.OrderDemo.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import ru.netology.OrderDemo.model.Order;
import ru.netology.OrderDemo.model.OrderItem;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

@Repository
public class OrderRepository {
    private final OrderItemRepository orderItemRepository;
    private final Map<Integer, Order> order = new ConcurrentHashMap<>();

    @Autowired
    public OrderRepository(OrderItemRepository orderItemRepository) {
        this.orderItemRepository = orderItemRepository;
        orderInit();
    }

    public List<Order> getAllOrder() {
        return new ArrayList<>(order.values());
    }

    public Optional<Order> getOrderByOrderId(int orderId) {
        return Optional.ofNullable(order.get(orderId));
    }

    public List<Order> getOrderByUserId(int userId) {
        return getAllOrder().stream()
                .filter(order -> order.getUserId() == userId)
                .collect(Collectors.toUnmodifiableList());
    }

    private void orderInit() {
        List<OrderItem> itemsList1 = orderItemRepository.getOrderItemsById(1);
        Order oh1 = new Order(1, 1, "RUB", itemsList1);

        List<OrderItem> itemsList2 = orderItemRepository.getOrderItemsById(2);
        Order oh2 = new Order(2, 2, "RUB", itemsList2);

        List<OrderItem> itemsList3 = orderItemRepository.getOrderItemsById(3);
        Order oh3 = new Order(3, 3, "RUB", itemsList3);

        order.put(1, oh1);
        order.put(2, oh2);
        order.put(3, oh3);
    }


}
