package com.shopify.order.service;

import com.shopify.order.request.OrderRequest;

public interface IOrderService {
	
	public void createOrder(OrderRequest OrderRequest);
	
	public int fetchOrder(int orderId);

}
