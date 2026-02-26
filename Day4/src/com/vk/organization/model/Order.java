package com.vk.organization.model;

public class Order {
	private String username;
	private String product;
	private int quantity;
	public Order(String username, String product, int quantity) {
		super();
		this.username = username;
		this.product = product;
		this.quantity = quantity;
	}
	
	public String getUsername() {
		return username;
	}
	
	public String getProduct() {
		return product;
	}
	
	public int getQuantity() {
		return quantity;
	}
	
	public String toString() {
		return "Order [username=" + username + ", product=" + product + ", quantity=" + quantity + "]";
	}
}
