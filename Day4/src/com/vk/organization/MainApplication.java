package com.vk.organization;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import com.vk.organization.model.Order;
import com.vk.organization.service.OrderService;
import com.vk.organization.thread.OrderTask;



public class MainApplication {

	public static void main(String[] args) {
		OrderService orderService = new OrderService();
		ExecutorService executor = Executors.newFixedThreadPool(3);
		
		for(int i=1; i<=5; i++) {
			Order order = new Order("User"+i, "ProductA", 2);
			executor.execute(new OrderTask(orderService, order));
			
			
		}
	}

}
