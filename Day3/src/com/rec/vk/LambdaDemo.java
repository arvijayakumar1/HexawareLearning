package com.rec.vk;

public class LambdaDemo {
public static void main(String[] args) {
	Calculator calculator=(a,b)->a+b;
    System.out.println(calculator.add(5,3));
}
}
