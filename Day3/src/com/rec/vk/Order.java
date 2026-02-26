package com.rec.vk;

public class Order {
	int id;
	String name;
	double amount;
	
	public Order(int id, String name, int amount) {
		this.id=id;
		this.name=name;
		this.amount=amount;
	}
	
	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public double getAmount() {
		return amount;
	}

	public String toString() {
		return "Order [id=" + id + ", name=" + name + ", amount=" + amount + "]";
	}
}
