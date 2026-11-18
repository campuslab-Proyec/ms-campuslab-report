package com.campuslab.ms_campuslab_report.Service;

import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

@Component
public class LiveBookingStats {

    private final ConcurrentHashMap<String, String> statusByBooking = new ConcurrentHashMap<>();
    private volatile Instant lastEventAt;

    public void apply(String bookingId, String status) {
        statusByBooking.put(bookingId, status);
        lastEventAt = Instant.now();
    }

    public Map<String, Long> countsByStatus() {
        return statusByBooking.values().stream()
                .collect(Collectors.groupingBy(s -> s, TreeMap::new, Collectors.counting()));
    }

    public Map<String, Object> snapshot() {
        Map<String, Object> out = new LinkedHashMap<>();
        out.put("totalBookings", statusByBooking.size());
        out.put("byStatus", countsByStatus());
        out.put("lastEventAt", lastEventAt == null ? null : lastEventAt.toString());
        return out;
    }
}