package com.shopify.order.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.shopify.order.entity.OrderEntity;

@Repository
public interface OrderRepo extends JpaRepository<OrderEntity, Integer> {

	public OrderEntity findByOrderId(int orderId);

	public OrderEntity findAll(int orderId);
}
