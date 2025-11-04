package com.gridnine.testing.util;

import com.gridnine.testing.Flight;
import com.gridnine.testing.FlightFilter;

import java.util.List;
import java.util.stream.Collectors;

public class FlightFilterEngine {

    public static List<Flight> excludedBy(List<Flight> flights, FlightFilter filter) {
        return flights.stream()
                .filter(filter::test)
                .collect(Collectors.toList());
    }

    public static List<Flight> passedBy(List<Flight> flights, FlightFilter filter) {
        return flights.stream()
                .filter(f -> !filter.test(f))
                .collect(Collectors.toList());
    }
}