package com.quickcart.quickcart.order;

import java.util.List;

import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/demo/orders")
public class OrderDemoController {

    private final OrderJpaRepository orders;

    public OrderDemoController(OrderJpaRepository orders) {
        this.orders = orders;
    }
    
    @Transactional(readOnly = true)
    @GetMapping("/n-plus-one")
    public List<String> nPlusOne() {
        return orders.findAll().stream()
                .map(o -> "Order #" + o.getId() + ": " + o.getItems().size() + " items")
                .toList();
    }

    @GetMapping("/fixed")
    public List<String> fixed() {
        return orders.findAllWithItems().stream()
                .map(o -> "Order #" + o.getId() + ": " + o.getItems().size() + " items")
                .toList();
    }
}