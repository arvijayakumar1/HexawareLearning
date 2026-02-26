package com.vk.organization.service;

public class OrderService1 {
public int calculateTotal(int price, int quantity) {
	return price * quantity;
}
public String placeOrder(int quantity) {
	if(quantity > 0) {
		return "Order placed successfully for quantity: " + quantity;
	} else {
		return "Invalid quantity. Order not placed.";
	}
}
}