package com.xworkz.food.vegfood;

import com.xworkz.food.dto.VegFoodDto;

import java.util.Comparator;

public class VegFoofDtoFoodNameComparator implements Comparator<VegFoodDto> {

    @Override
    public int compare(VegFoodDto o1, VegFoodDto o2) {
        return o1.getFoodName().compareTo(o2.getFoodName());
    }
}
