package com.xworkz.lamda;

import java.util.Map;

public class LambdaRunner {

    public static void main(String[] args) {

        Ticket ticket = () ->
                System.out.println("Ticket Booked Successfully");


        ticket.book();


        FoodOrder foodOrder = () -> System.out.println("Food Order Placed Successfully");

        foodOrder.order();

        Workout workout = (exercise)->    System.out.println("Today's exercise is " + exercise);

        workout.train("Chest");



        PatientDetails patientDetails =(patientName,age) -> {
            System.out.println("Patient Name:" + patientName );
            System.out.println("Patient Age:"+age);

        };
        patientDetails.display("ravi",29);


        MealPrice mealPrice =()->  260;
        System.out.println("MealPrice:"+mealPrice.getPrice());


        Movie movie = ()-> "Kantara";
        System.out.println("Movie:"+movie.getMovieName());


        AccountBalance balance =(accountHolder)-> 3000.00;
        System.out.println("Account Holder: Ravi");
        System.out.println("Account Balance: " + balance.getBalance("Ravi"));





    }
}
