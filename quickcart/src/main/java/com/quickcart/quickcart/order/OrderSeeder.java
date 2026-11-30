package com.quickcart.quickcart.order;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.quickcart.quickcart.catalog.persistence.ProductEntity;
import com.quickcart.quickcart.catalog.persistence.ProductJpaRepository;

@Component
public class OrderSeeder implements CommandLineRunner {
	
	private final CustomerJpaRepository customers;
	private final OrderJpaRepository orders;
	private final ProductJpaRepository products;
	
	public OrderSeeder(CustomerJpaRepository customers, OrderJpaRepository orders, ProductJpaRepository products) {
		this.customers = customers;
		this.orders = orders;
		this.products = products;
	}

	@Override
    @Transactional
    public void run(String... args) {
        List<ProductEntity> all = products.findAll();
        if (orders.count() > 0 || all.size() < 2) {
            return;
        }
        CustomerEntity asha = customers.save(new CustomerEntity("Asha", "asha@example.com"));
        CustomerEntity ravi = customers.save(new CustomerEntity("Ravi", "ravi@example.com"));

        for (int i = 1; i <= 4; i++) {
            OrderEntity order = new OrderEntity(i % 2 == 0 ? ravi : asha);
            order.addItem(all.get(0), i);
            order.addItem(all.get(1), 1);
            orders.save(order);
        }
        System.out.println(">>> Seeded 2 customers and 4 orders");
	}
	

}
