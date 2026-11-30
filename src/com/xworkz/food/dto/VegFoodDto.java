package com.xworkz.food.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString
@AllArgsConstructor



public class VegFoodDto implements Comparable<VegFoodDto> {
    private int foodId;
    private String foodName;
    private double foodPrice;
    private String foodType;
    private boolean available;



    @Override
    public int compareTo(VegFoodDto vegFoodDto) {
        return this.foodId - vegFoodDto.foodId;
    }
}
