package com.xworkz.food.vegfood;

import com.xworkz.food.dto.VegFoodDto;

import java.util.Comparator;

public class VegFoodDtoFoodTypeComparator implements Comparator<VegFoodDto> {
    @Override
    public int compare(VegFoodDto o1, VegFoodDto o2) {
        return o1.getFoodType().compareTo(o2.getFoodType());
    }
}
