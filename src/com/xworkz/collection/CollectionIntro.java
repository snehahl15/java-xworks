package com.xworkz.collection;

import java.util.ArrayList;
import java.util.List;

public class CollectionIntro {
    public static void main(String[] args) {
        List<String> employees = new ArrayList<String>();

         employees.add("sneha");
         employees.add("pradeep");
         employees.add("Koala");
         employees.add("Dilip");

        System.out.println("Employees:"+employees);

        System.out.println("Size:"+employees.size());

        employees.remove("Sneha");
        System.out.println("employees after removing:"+employees);


    }
}
