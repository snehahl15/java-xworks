package com.xworkz.food.vegfood;

import com.xworkz.food.dto.VegFoodDto;

import java.util.Comparator;

public class VegFoodDtoFoodAvailableComparator implements Comparator<VegFoodDto> {
    @Override
    public int compare(VegFoodDto o1, VegFoodDto o2) {
        return Boolean.compare(o2.isAvailable(),o1.isAvailable());
    }
}
