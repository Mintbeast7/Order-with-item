package com.shopify.order.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.shopify.order.controller.OrderController;
import com.shopify.order.entity.OrderEntity;
import com.shopify.order.entity.OrderItemEntity;
import com.shopify.order.repo.OrderRepo;
import com.shopify.order.request.OrderItemRequest;
import com.shopify.order.request.OrderRequest;
import com.shopify.order.service.IOrderService;

@Service
public class OrderService implements IOrderService {

	@Autowired
	OrderRepo orderRepo;

	@Override
	public void createOrder(OrderRequest OrderRequest) {

		OrderEntity entity1 = new OrderEntity(); // create ONE Order object

		// 1 . id - auto generated, need to do nothing

		// 2 . I have set status manually
		entity1.setOrderStatus(OrderRequest.getOrderStatus()); // set order fields

//		List<OrderItemRequest> items = OrderRequest.getItems(); // items from request JSON

		List<OrderItemEntity> entityItems = new ArrayList<>(); // empty list to store DB items

		// 3 . we are doing the below part to set the 3rd field in the OrderEntity
		// Object(the list)
		for (OrderItemRequest oir : OrderRequest.getItems()) { // loop through each request item

			OrderItemEntity entity2 = new OrderItemEntity(); // create ONE item entity (one DB row)

			entity2.setItemName(oir.getItemName()); // copy name
			entity2.setPrice(oir.getPrice()); // copy price
			entity2.setQty(oir.getQty()); // copy quantity

			entityItems.add(entity2); // add ONE item to list
		}

		entity1.setItems(entityItems); // it attaches the full item entities list to the order before saving

		orderRepo.save(entity1); // save order (items auto-saved via cascade)
	}

	@Override
	public int fetchOrder(int orderId) {
		OrderEntity orderEntity = orderRepo.findByOrderId(orderId);
		List<OrderItemEntity> items = orderEntity.getItems();
		for(OrderItemEntity oie : items) {
			System.out.println(oie.getOrderItemId());
			System.out.println(oie.getItemName());
		}
		return orderEntity.getOrderId();
	}
	
	
}