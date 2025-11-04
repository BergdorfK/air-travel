package com.gridnine.testing;

import com.gridnine.testing.filters.ArrivalBeforeDepartureFilter;
import com.gridnine.testing.filters.DepartureBeforeNowFilter;
import com.gridnine.testing.filters.GroundTimeExceedsFilter;
import com.gridnine.testing.util.FlightFilterEngine;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Flight> flights = FlightBuilder.createFlights();

        System.out.println("All flights:");
        printFlights(flights);
        System.out.println("---------------------------------------------------");

        List<FlightFilter> filters = new ArrayList<>();
        filters.add(new DepartureBeforeNowFilter());
        filters.add(new ArrivalBeforeDepartureFilter());
        filters.add(new GroundTimeExceedsFilter(Duration.ofHours(2)));

        for (FlightFilter filter : filters) {
            System.out.println("Excluded by rule: " + filter.name());
            List<Flight> excluded = FlightFilterEngine.excludedBy(flights, filter);
            if (excluded.isEmpty()) {
                System.out.println("  (none)");
            } else {
                printFlights(excluded);
            }
            System.out.println("---------------------------------------------------");
        }

        List<Flight> remaining = flights;
        for (FlightFilter filter : filters) {
            remaining = FlightFilterEngine.passedBy(remaining, filter);
        }

        System.out.println("Flights that passed all filters:");
        printFlights(remaining);
    }

    private static void printFlights(List<Flight> flights) {
        if (flights.isEmpty()) {
            System.out.println("  (none)");
            return;
        }
        int i = 1;
        for (Flight f : flights) {
            System.out.printf("%2d) %s%n", i++, f);
        }
    }
}