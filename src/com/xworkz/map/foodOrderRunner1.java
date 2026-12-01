package com.xworkz.map;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class foodOrderRunner1 {
    public static void main(String[] args) {
        Map<Integer,String> foodOrderMap = new HashMap<>();
        foodOrderMap.put(201,"Masala dosa");
        foodOrderMap.put(202,"panner biriyami");
        foodOrderMap.put(203,"gobi manchurian");
        foodOrderMap.put(204,"veg fried rice");
        foodOrderMap.put(205,"mushroom manchurian");


        //keySet

        Set<Integer> keys= foodOrderMap.keySet();
        for(Integer i:keys){
            System.out.println(i);

        }

        //values
        Collection<String> values = foodOrderMap.values();

        for(String s:values){
            System.out.println(s);
        }

        //entryset()
        Set<Map.Entry<Integer,String>>  entries= foodOrderMap.entrySet();
        for (Map.Entry<Integer,String> entry:entries){
            System.out.println("order ID:"+entry.getKey());
            System.out.println("Food Name:"+entry.getValue());
        }

    }
}
