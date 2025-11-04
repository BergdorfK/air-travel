package com.gridnine.testing.filters;

import com.gridnine.testing.Flight;
import com.gridnine.testing.FlightFilter;

import java.time.LocalDateTime;

public class DepartureBeforeNowFilter implements FlightFilter {

    @Override
    public boolean test(Flight flight) {
        LocalDateTime now = LocalDateTime.now();
        return flight.getSegments().stream()
                .anyMatch(s -> s.getDepartureDate().isBefore(now));
    }

    @Override
    public String name() {
        return "Departure before now";
    }
}