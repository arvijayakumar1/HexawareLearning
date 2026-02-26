package com.rec.vk;

import java.util.*;

public class MyExcercise {
	public static void main(String[] args) {
        List<Integer> list= Arrays.asList(2,3,4,5,6,4,5,7);
        System.out.println("Tradition For Loop");
        for(int index=0;index<list.size();index++){
            System.out.println(list.get(index));
        }
        System.out.println("Enhanced For Loop");
        for(int data:list){
            System.out.println(data);
        }
        System.out.println("Special For loop");
        list.forEach(data->System.out.println(data));
    }
}
