package com.quickcart.quickcart.order;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.quickcart.quickcart.catalog.persistence.ProductEntity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "Orders")
public class OrderEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "customer_Id")
	private CustomerEntity customer;
	
	@Enumerated(EnumType.STRING)
	@Column(nullable = false, length = 20)
	private OrderStatus status;
	
	@Column(nullable = false)
	private Instant createdAt;
	
	@OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<OrderItemEntity> items = new ArrayList<>();
	
	protected OrderEntity() {}
	
	public OrderEntity(CustomerEntity customer) {
		this.customer = customer;
		this.status = OrderStatus.NEW;
		this.createdAt = Instant.now();
	}
	
	public void addItem(ProductEntity product, int quantity) {
		items.add(new OrderItemEntity(this, product, quantity, product.getPrice()));
	}
	
	 public Long getId() { return id; }
	    public CustomerEntity getCustomer() { return customer; }
	    public OrderStatus getStatus() { return status; }
	    public Instant getCreatedAt() { return createdAt; }
	    public List<OrderItemEntity> getItems() { return Collections.unmodifiableList(items);}
	
}
