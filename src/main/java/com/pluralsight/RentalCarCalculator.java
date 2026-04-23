package com.pluralsight;

import java.sql.SQLOutput;
import java.util.Scanner;

public class RentalCarCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Pick Up Date
        System.out.println("Pick Up Date");
        String pickUpdate = scanner.nextLine();

        //days of use
        System.out.println("Days of use");
        int daysOfUse = scanner.nextInt();
        scanner.nextLine();

        //electronic toll tag
        System.out.println("Electronic toll tag");
        String hasElectricTollTag = scanner.nextLine();

        //Want a GPS
        System.out.println(" Want a GPS");
        String wantGPS = scanner.nextLine();


        //RoadSide Assitance
        System.out.println(" Do you want roadside assistance?");
        String hasRoadsideAssistance = scanner.nextLine();


        // age
        System.out.println("What is your age?");
        int age = scanner.nextInt();

        double price = 29.99;
        price *= daysOfUse;
d


    }
}
