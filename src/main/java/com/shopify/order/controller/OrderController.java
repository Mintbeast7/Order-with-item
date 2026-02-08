package com.shopify.order.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.shopify.order.request.OrderRequest;
import com.shopify.order.service.IOrderService;

@RestController
@RequestMapping("/order/")
public class OrderController {

	@Autowired
	IOrderService iOrderService;
	
	@PostMapping("/placeOrder")
	public ResponseEntity placeOrder(@RequestBody OrderRequest orderRequest) {
		iOrderService.createOrder(orderRequest);
		return ResponseEntity.ok(HttpStatus.OK);		
	}
	
	@GetMapping("/getorder")
	public String getOrders(@RequestParam int orderId) {
		return "" + iOrderService.fetchOrder(orderId);	
	}
}
