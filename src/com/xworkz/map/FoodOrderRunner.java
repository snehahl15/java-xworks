package com.xworkz.map;

import java.util.HashMap;
import java.util.Map;

public class FoodOrderRunner {
    public static void main(String[] args) {
        Map<Integer,String> foodOrderMap1 = new HashMap<Integer,String>();

        foodOrderMap1.put(201,"Masala Dosa");
        foodOrderMap1.put(202,"paneer Biriyani");
        foodOrderMap1.put(203,"gobi manchuriyan");
        foodOrderMap1.put(204,"veg Fried Rice");

        Map<Integer,String> foodOrderMap2 = new HashMap<>();
        foodOrderMap2.put(205,"Mushroom Manchurian");
        foodOrderMap2.put(206,"cheese sandwich");
        foodOrderMap2.put(207,"veg momos");
        foodOrderMap2.put(208,"pav bhaji");


        Map<Integer,String> foodOrderMap3 = new HashMap<>();
        foodOrderMap3.put(209,"cheese pizza");
        foodOrderMap3.put(210,"veg burger");
        foodOrderMap3.put(211,"spring rolls");
        foodOrderMap3.put(212,"chocolate brownie");

        Map<Integer,String> foodOrdes = new HashMap<>();
        foodOrdes.putAll(foodOrderMap1);
        foodOrdes.putAll(foodOrderMap2);
        foodOrdes.putAll(foodOrderMap3);

        System.out.println(foodOrdes);

        //get
        System.out.println("get method");
        String str = foodOrdes.get(201);
        System.out.println(str);

        //remove
        String str1 = foodOrdes.remove(201);
        System.out.println(foodOrdes);

        //check key
      boolean isContain = foodOrdes.containsKey(201);
        System.out.println(isContain);

        boolean isContain1 = foodOrdes.containsKey(202);
        System.out.println(isContain1);

        //check value
        System.out.println( foodOrdes.containsValue("Masala Dosa"));

        System.out.println( foodOrdes.containsValue("paneer Biriyani"));

        //size
        System.out.println(foodOrdes.size());

        //check empty

        System.out.println(foodOrdes.isEmpty());

        //get all keys
        System.out.println(foodOrdes.keySet());

        //get all values
        System.out.println(foodOrdes.values());

        //get all entries
        System.out.println(foodOrdes.entrySet());

        //replace
        foodOrdes.replace(202,"plain dosa");

        //clear
        foodOrdes.clear();
        System.out.println(foodOrdes);












    }
}
