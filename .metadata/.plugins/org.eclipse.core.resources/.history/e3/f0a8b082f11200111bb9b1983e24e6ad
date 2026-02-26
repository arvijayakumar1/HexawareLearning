package com.vk.organization.test;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import com.vk.organization.service.OrderService1;

public class OrderServiceTest {

	@Test
	public void testCalculateTotal() {
		OrderService1 orderService = new OrderService1();
		int total = orderService.calculateTotal(100, 2);
		assertEquals(200, total);
	}
	@Test
	public void	testPlaceOrder() {
		OrderService1 orderService = new OrderService1();
		String result = orderService.placeOrder(5);
		assertEquals("Order placed successfully for quantity: 5", result);
		
		result = orderService.placeOrder(-1);
		assertEquals("Invalid quantity. Order not placed.", result);
	}
}
