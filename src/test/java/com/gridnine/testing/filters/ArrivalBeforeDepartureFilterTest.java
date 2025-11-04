package com.gridnine.testing.filters;

import com.gridnine.testing.Flight;
import com.gridnine.testing.FlightBuilder;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class ArrivalBeforeDepartureFilterTest {

    @Test
    public void testArrivalBeforeDeparture() {
        List<Flight> flights = FlightBuilder.createFlights();
        ArrivalBeforeDepartureFilter filter = new ArrivalBeforeDepartureFilter();
        boolean anyExcluded = flights.stream().anyMatch(filter::test);
        assertTrue(anyExcluded, "Expected at least one flight to be excluded by ArrivalBeforeDepartureFilter");
    }
}
