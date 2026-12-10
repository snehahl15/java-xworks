package com.xworkz.exception;

import java.util.Scanner;

public class ExceptionRunner {
    public static void main(String[] args) {
     /*   System.out.println("main started");
        try {
            String str = null;
            String str1 = "";
            str.equals(str1);
        }catch (NullPointerException e){
            System.out.println("please provide correct input");
        }
        System.out.println("main ended"); */

       /*
        System.out.println("main started");
        try {
            String str = "78a";
            Integer.parseInt(str);
            System.out.println(str);
        }catch (NumberFormatException e){
            System.out.println("invalid number format");
        }
        System.out.println("main ended");*/
        /*
        System.out.println("main started");
        try {
            int div = 70 / 0;

        }catch (ArithmeticException e){
            System.out.println("cannot divide by zero");
        }
        System.out.println("main ended");*/
        Scanner sc  =  new Scanner(System.in);
        System.out.println("main started");

        int age = sc.nextInt();


        System.out.println("main ended");



    }
}
