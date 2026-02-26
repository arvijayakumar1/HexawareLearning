package com.rec.vk;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class FunctionalInterfaceDemo {

	public static void main(String[] args) {
		List<Order> ordersList = new ArrayList<>(List.of(
                new Order(1, "Vijay", 500),
                new Order(2, "Kumar", 300),
                new Order(3, "Divya", 700),
                new Order(4, "Sravan", 200),
                new Order(5, "Adithya", 600),
                new Order(6, "Adithya", 800)
        ));
		
		Order order=new Order(1, "Vijay", 500);
		//(o) -> {} Functional Interface
		PizzaProcessor pizzaProcessor=(o)->	System.out.println("Processing order for "+o);
		pizzaProcessor.process(order);
		
		//Supplier Functional Interface
		Supplier<String> specialToppings=()->"Cheese, Olives, Jalapenos";
		System.out.println("Todays Special: "+specialToppings.get());
		
		//Consumer Functional Interface
		Consumer<Order> printBill = (o) -> System.out.println("Bill for order "+o.getId()+": $"+o.getName()+": $"+o.getAmount());
		ordersList.forEach(printBill);
		printBill.accept(order);
		
		//Function Functional Interface
		Function<Order, Double> finalPriceWithDelivery = (o) -> o.getAmount() + 40;  
		System.out.println("The Final Amount to be paid "+finalPriceWithDelivery.apply(order));
		ordersList.forEach(o -> System.out.println(o.getName() + " have to pay : $"+finalPriceWithDelivery.apply(o)));
		
		//Predicate Functional Interface
		Predicate<Order> freeDesertApplied = (o) -> o.getAmount() > 500;
		System.out.println(freeDesertApplied.test(order) ? "Free Desert Applied" : "No Free Desert");
		ordersList.forEach(o -> System.out.println(freeDesertApplied.test(o) ? "Customer Name : "+o.getName()+" Amount : "+finalPriceWithDelivery.apply(o)+" Free Desert Applied" : "Customer Name : "+o.getName()+" Amount : "+finalPriceWithDelivery.apply(o)+" No Free Desert"));
		System.out.println();
		//Method Reference
		ordersList.forEach(System.out::println);
		System.out.println("Sorting Orders based on Amount in Descending Order : "); 
		//Comparator and Sorting
		ordersList.sort(Comparator.comparing(Order::getAmount).reversed());
		ordersList.forEach(System.out::println);
		
		System.out.println("Sorting Orders based on Name in Descending Order : "); 
		//Comparator and Sorting
		ordersList.sort(Comparator.comparing(Order::getName).reversed());
		ordersList.forEach(System.out::println);
		
		//ordersList.sort((o1,o2)->Double.compare(o2.getAmount(), o1.getAmount()));
		double totalSales=ordersList.stream().mapToDouble(Order::getAmount).sum();
		System.out.println("Total Sales : $"+totalSales);
		
		double avg =	ordersList.stream().mapToDouble(Order::getAmount).average().orElse(0);
		System.out.println("Average Sales : $"+avg);
		
		Optional<Order> maxOrder=ordersList.stream().max(Comparator.comparing(Order::getAmount));
		maxOrder.ifPresent(System.out::println);
		
		Predicate<Order> checkgt400 = o -> o.getAmount() > 400;
		
		long count=ordersList.stream().filter(checkgt400).count();
		
		System.out.println("Number of orders greater than $400 : "+count);
		
	}

}
