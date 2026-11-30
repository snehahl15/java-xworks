package com.xworkz.food;

import com.xworkz.food.dto.VegFoodDto;
import com.xworkz.food.vegfood.VegFoodDtoFoodAvailableComparator;
import com.xworkz.food.vegfood.VegFoodDtoFoodPriceComparator;
import com.xworkz.food.vegfood.VegFoodDtoFoodTypeComparator;
import com.xworkz.food.vegfood.VegFoofDtoFoodNameComparator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class VegFoodDtoRunner {
    public static void main(String[] args) {
        List<VegFoodDto> list = new ArrayList<>();

        list.add(new VegFoodDto(3, "Dosa", 40, "Breakfast", false));
        list.add(new VegFoodDto(1, "Meals", 100, "Lunch", true));
        list.add(new VegFoodDto(2, "Idli", 30, "Breakfast", false));


        for(VegFoodDto foodDto : list){
            System.out.println(foodDto);
        }

        System.out.println("Sorting based on id");
        Collections.sort(list);
        for (VegFoodDto foodDto : list){
            System.out.println(foodDto);

        }

        System.out.println("Sorting based on name");
        Collections.sort(list,new VegFoofDtoFoodNameComparator());
        for (VegFoodDto foodDto:list){
            System.out.println(foodDto);
        }

        System.out.println("sorting based on price");
        Collections.sort(list,new VegFoodDtoFoodPriceComparator());
        for (VegFoodDto foodDto:list){
            System.out.println(foodDto);
        }

        System.out.println("sorting based on food type");
        Collections.sort(list,new VegFoodDtoFoodTypeComparator());

        for (VegFoodDto foodDto:list){
            System.out.println(foodDto);
        }

        System.out.println("sorting based on isAvailbale");
        Collections.sort(list,new VegFoodDtoFoodAvailableComparator());
        for (VegFoodDto foodDto:list){
            System.out.println(foodDto);
        }
    }
}
