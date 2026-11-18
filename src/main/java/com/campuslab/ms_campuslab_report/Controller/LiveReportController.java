package com.campuslab.ms_campuslab_report.Controller;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.campuslab.ms_campuslab_report.Service.LiveBookingStats;

@RestController
@RequestMapping("/api/report")
public class LiveReportController {

    private final LiveBookingStats stats;

    public LiveReportController(LiveBookingStats stats) {
        this.stats = stats;
    }

    @GetMapping("/live")
    public Map<String, Object> live() {
        return stats.snapshot();
    }
}