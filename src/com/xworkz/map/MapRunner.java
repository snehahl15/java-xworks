package com.xworkz.map;

import com.xworkz.map.cocunut.Cocco;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class MapRunner {
    public static void main(String[] args) {
        Map<Integer , Cocco> map = new HashMap<>();

        map.put(1, new Cocco(1, 100.00, "coco_gold"));
        map.put(2, new Cocco(2, 90.00, "tender_drop"));
        map.put(3, new Cocco(3, 80.00, "coco_fresh"));
        map.put(4, new Cocco(4, 110.00, "green_harvest"));
        map.put(5, new Cocco(5, 120.00, "coco_world"));
        map.put(6, new Cocco(6, 95.00, "nature_coco"));
        map.put(7, new Cocco(7, 85.00, "coco_king"));
        map.put(8, new Cocco(8, 105.00, "palm_drop"));
        map.put(9, new Cocco(9, 115.00, "coco_valley"));
        map.put(10, new Cocco(10, 125.00, "fresh_palm"));

        map.put(11, new Cocco(11, 130.00, "coco_magic"));
        map.put(12, new Cocco(12, 140.00, "golden_nut"));
        map.put(13, new Cocco(13, 150.00, "pure_coco"));
        map.put(14, new Cocco(14, 160.00, "coco_farm"));
        map.put(15, new Cocco(15, 170.00, "palm_paradise"));
        map.put(16, new Cocco(16, 180.00, "coco_life"));
        map.put(17, new Cocco(17, 190.00, "nutri_coco"));
        map.put(18, new Cocco(18, 200.00, "coco_bloom"));
        map.put(19, new Cocco(19, 210.00, "tropical_nut"));
        map.put(20, new Cocco(20, 220.00, "coco_delight"));

        map.put(21, new Cocco(21, 230.00, "palm_fresh"));
        map.put(22, new Cocco(22, 240.00, "coco_star"));
        map.put(23, new Cocco(23, 250.00, "island_coco"));
        map.put(24, new Cocco(24, 260.00, "coco_hub"));
        map.put(25, new Cocco(25, 270.00, "nature_nut"));
        map.put(26, new Cocco(26, 280.00, "coco_mart"));
        map.put(27, new Cocco(27, 290.00, "palm_queen"));
        map.put(28, new Cocco(28, 300.00, "coco_basket"));
        map.put(29, new Cocco(29, 310.00, "green_nut"));
        map.put(30, new Cocco(30, 320.00, "coco_care"));

        map.put(31, new Cocco(31, 330.00, "tender_king"));
        map.put(32, new Cocco(32, 340.00, "coco_crown"));
        map.put(33, new Cocco(33, 350.00, "palm_gold"));
        map.put(34, new Cocco(34, 360.00, "coco_haven"));
        map.put(35, new Cocco(35, 370.00, "nut_world"));
        map.put(36, new Cocco(36, 380.00, "coco_corner"));
        map.put(37, new Cocco(37, 390.00, "palm_glory"));
        map.put(38, new Cocco(38, 400.00, "coco_bliss"));
        map.put(39, new Cocco(39, 410.00, "tropical_gold"));
        map.put(40, new Cocco(40, 420.00, "coco_splash"));

        map.put(41, new Cocco(41, 430.00, "palm_forest"));
        map.put(42, new Cocco(42, 440.00, "coco_nest"));
        map.put(43, new Cocco(43, 450.00, "green_paradise"));
        map.put(44, new Cocco(44, 460.00, "coco_fusion"));
        map.put(45, new Cocco(45, 470.00, "palm_pride"));
        map.put(46, new Cocco(46, 480.00, "coco_crush"));
        map.put(47, new Cocco(47, 490.00, "nutri_palm"));
        map.put(48, new Cocco(48, 500.00, "coco_harvest"));
        map.put(49, new Cocco(49, 510.00, "palm_delight"));
        map.put(50, new Cocco(50, 520.00, "coco_empire"));

 /*       System.out.println(map);

        System.out.println(map.get(50));*/

        /*Set set = new TreeSet
        * TreeSet.add("")
        * TreeSet.add(45678)
        * ClassCastException*/


        Set<Integer> integers = map.keySet();
        for (Integer i:integers){
            System.out.println(i);

        }

        Set<Map.Entry<Integer ,Cocco>> entries = map.entrySet();
        for(Map.Entry<Integer ,Cocco> entry:entries){
            System.out.println(entry.getKey());
            System.out.println(entry.getValue());
        }
    }
}
