package com.pluralsight;

public class MainApp {
    public static void main(String[] args) {
        //Step 1
        System.out.println("Step 1:");

        // Question 1 - highest vehicle price
        int bobSalary = 150000;
        int garySalary = 95000;
        int highSalary = Math.max(bobSalary, garySalary);

        System.out.printf("The highest salary is: %d",highSalary);
        System.out.println();

        //Question 2 - smallest vehicle price
        int carPrice = 20000;
        int truckPrice = 200000;
        int smallestPrice = Math.min(carPrice, truckPrice);
        System.out.printf("The smallest car price is: %d", smallestPrice);
        System.out.println();

        //Question 3 - area of a circle
        double radius = 7.25;
        double circle_area = Math.PI*Math.pow(radius, 2);
        System.out.printf("Here is the area: %.2f", circle_area);
        System.out.println();

        //Question 4 - square root
        double variable = 5.0;
        double square_root = Math.pow(variable, 2);
        System.out.printf("Display the square root: %.2f", square_root);
        System.out.println();

        //Question 5 - display distance


        //Question 6 - distance between points
        double negative_variable = -3.8;
        double absolute = Math.abs(negative_variable);
        System.out.printf("Absolute variable: %.2f", absolute);
        System.out.println();

        //Question 7 - random number
        int random_number = (int) (Math.random() * 1);
        System.out.printf("Here is my random number: %d", random_number);
        System.out.println();

        //Question 8 - calculate minutes in 24 days
        int days = 24;
        int minutes_hour = 60;
        int day_hours = 24;

        int calculation = minutes_hour * day_hours;
        calculation *= days;

        System.out.printf("Minutes in 24 days: %d", calculation);
        System.out.println();








    }
}