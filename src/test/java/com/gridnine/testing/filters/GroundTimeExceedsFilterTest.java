package com.gridnine.testing.filters;

import com.gridnine.testing.Flight;
import com.gridnine.testing.FlightBuilder;
import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class GroundTimeExceedsFilterTest {

    @Test
    public void testGroundTimeExceeds() {
        List<Flight> flights = FlightBuilder.createFlights();
        GroundTimeExceedsFilter filter = new GroundTimeExceedsFilter(Duration.ofHours(2));
        boolean anyExcluded = flights.stream().anyMatch(filter::test);
        assertTrue(anyExcluded, "Expected at least one flight to be excluded by GroundTimeExceedsFilter");
    }
}
