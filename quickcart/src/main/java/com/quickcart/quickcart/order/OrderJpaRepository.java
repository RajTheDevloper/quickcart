package com.quickcart.quickcart.order;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface OrderJpaRepository extends JpaRepository<OrderEntity, Long>{
	
	@Query("select o from OrderEntity o Left join fetch	o.items")
	List<OrderEntity> findAllWithItems();

}
