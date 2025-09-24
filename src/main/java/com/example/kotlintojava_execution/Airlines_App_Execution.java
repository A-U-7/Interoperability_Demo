package com.example.kotlintojava_execution;


import com.kotlin_learning.com.kotlin_learning.*;

import java.util.List;

public class Airlines_App_Execution {
    public static void main(String[] args) {

        FlightDatabase db = FlightDatabase.INSTANCE;
        

        db.addFlight(new IndiGoFlight("F101", "BLR", "DEL", 1694853000L, 1694859000L, 4500));
        db.addFlight(new AirIndiaFlight("F102", "BLR", "DEL", 1694856000L, 1694862000L, 5200));
        db.addFlight(new IndiGoFlight("F103", "BLR", "DEL", 1694859000L, 1694865000L, 4800));

        System.out.println("  Search BLR -> DEL under ₹5000:");

        List<Flight> results = db.searchFlights("BLR", "DEL", 5000);
        results.forEach(System.out::println);

        System.out.println("  Get flight by ID (F102):");
        // Using Kotlin's nullable type (Flight? in Kotlin)
        Flight flight = db.getFlightById("F102");
        System.out.println(flight);

        System.out.println("  All available flights:");
        db.getAllFlights().forEach(System.out::println);
        
        // Accessing the airline instances through the companion object
        System.out.println(" Airline information:");

        System.out.println(Airline.AIR_INDIA);
        System.out.println(Airline.INDIGO);

    }
}
