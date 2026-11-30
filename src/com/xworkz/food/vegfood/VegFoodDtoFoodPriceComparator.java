package com.xworkz.food.vegfood;

import com.xworkz.food.dto.VegFoodDto;

import java.util.Comparator;

public class VegFoodDtoFoodPriceComparator implements Comparator<VegFoodDto> {


    @Override
    public int compare(VegFoodDto o1, VegFoodDto o2) {
        return (int) (o1.getFoodPrice()- o2.getFoodPrice());
    }
}
