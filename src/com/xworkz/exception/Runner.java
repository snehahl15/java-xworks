package com.xworkz.exception;

public class Runner {
     static public void main(String... args) {
         System.out.println(method2());
         Runner runner  =  new Runner();
          runner.method3();
         String f=runner.method();
         System.out.println(f);
         runner.method4(21,"sneha");
        String method5= runner.method5("sham");
         System.out.println(method5);


    }
    public String method(){
        return "sneha";
    }

    public static int method2(){

         return 23;
    }
    public void method3(){
        System.out.println("method3");


    }
    public void method4(int age,String name){
        System.out.println("method 4");
    }
    public String method5(String name){
         return  "method 5";

    }



}
