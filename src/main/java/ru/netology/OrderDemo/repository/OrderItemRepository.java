package ru.netology.OrderDemo.repository;

import org.springframework.stereotype.Repository;
import ru.netology.OrderDemo.model.OrderItem;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

@Repository
public class OrderItemRepository {
    private final Map<Integer, OrderItem> orderItems = new ConcurrentHashMap<>();

    public OrderItemRepository() {
        itemsRepositoryInit();
    }

    public List<OrderItem> getAllOrderItems() {
        return new ArrayList<>(orderItems.values());
    }

    public List<OrderItem> getOrderItemsById(int orderId) {
        return getAllOrderItems().stream()
                .filter(item -> item.getOrderId() == orderId)
                .collect(Collectors.toUnmodifiableList());
    }

    private void itemsRepositoryInit() {
        OrderItem oa1 = new OrderItem(1, 1, "Крупа гречневая", 1.520, 219.99);
        OrderItem oa2 = new OrderItem(2, 1, "Макароны", 1.415, 279.99);
        OrderItem oa3 = new OrderItem(3, 2, "Мышь  USB", 2, 749.99);
        OrderItem oa4 = new OrderItem(4, 3, "Пиво Балтика3 0,5л", 4, 89.99);
        OrderItem oa5 = new OrderItem(5, 3, "Пиво Жигули Барное 0,45л", 2, 64.99);
        orderItems.put(1, oa1);
        orderItems.put(2, oa2);
        orderItems.put(3, oa3);
        orderItems.put(4, oa4);
        orderItems.put(5, oa5);
    }
}
