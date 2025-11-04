package com.gridnine.testing.filters;

import com.gridnine.testing.Flight;
import com.gridnine.testing.FlightFilter;
import com.gridnine.testing.Segment;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

public class GroundTimeExceedsFilter implements FlightFilter {

    private final Duration threshold;

    public GroundTimeExceedsFilter(Duration threshold) {
        this.threshold = threshold;
    }

    @Override
    public boolean test(Flight flight) {
        List<Segment> segments = flight.getSegments();
        if (segments.size() < 2) {
            return false;
        }
        Duration totalGround = Duration.ZERO;
        for (int i = 0; i < segments.size() - 1; i++) {
            LocalDateTime arrival = segments.get(i).getArrivalDate();
            LocalDateTime nextDeparture = segments.get(i + 1).getDepartureDate();
            Duration gap = Duration.between(arrival, nextDeparture);
            if (!gap.isNegative()) {
                totalGround = totalGround.plus(gap);
            }
        }
        return totalGround.compareTo(threshold) > 0;
    }

    @Override
    public String name() {
        return "Total ground time exceeds " + threshold.toHours() + " hours";
    }
}