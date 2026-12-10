package com.xworkz.exception;

public class DummyRunner {
    public static void main(String[] args) {
        System.out.println("main started");
        try {
            m1();
        }catch (NullPointerException e){
            e.printStackTrace();
        }
        System.out.println("main ended");


    }

    public static void m1() throws  NullPointerException{
        System.out.println("m1 started");
        m2();
        System.out.println("m1 ended");


    }

    public static void m2() throws  NullPointerException {
        System.out.println("m2 started");
        m3();
        System.out.println("m2 ended");

    }

    public static void m3() throws NullPointerException{
        System.out.println("m3 started");
       // String str = null;
       // str.equals("");
        m3();
        System.out.println("m3  ended");
    }
}

