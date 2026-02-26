package com.vk.organization.service;

import com.vk.organization.dao.OrderDAO;
import com.vk.organization.model.Order;

public class OrderService {
	private int stock = 10;
	
	public synchronized void placeOrder(Order order) {
		System.out.println(order.getUsername() + " wants to buy " + order.getQuantity() + " of " + order.getProduct());
		if(stock >= order.getQuantity()) {
			System.out.println("Placing order: " + order);
			stock -= order.getQuantity();
			System.out.println(order.getUsername()+"Order placed successfully. Remaining stock: " + stock);
			OrderDAO.saveOrder(order);
		} else {
			System.out.println("Insufficient stock for order: " + order);
		}
	}
}
