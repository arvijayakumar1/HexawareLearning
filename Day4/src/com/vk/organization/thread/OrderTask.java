package com.vk.organization.thread;

import com.vk.organization.model.Order;
import com.vk.organization.service.OrderService;

public class OrderTask implements Runnable{
	private OrderService orderService;
	private Order order;
	public OrderTask(OrderService orderService, Order order) {
		super();
		this.orderService = orderService;
		this.order = order;
	}
	
	public void run() {
		orderService.placeOrder(order);
	}
	
}
