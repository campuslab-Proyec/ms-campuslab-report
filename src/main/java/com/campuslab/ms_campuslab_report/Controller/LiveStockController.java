package com.campuslab.ms_campuslab_report.Controller;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.campuslab.ms_campuslab_report.Service.LiveStockView;

@RestController
@RequestMapping("/api/report")
public class LiveStockController {

    private final LiveStockView view;

    public LiveStockController(LiveStockView view) {
        this.view = view;
    }

    @GetMapping("/stock-live")
    public Map<String, Map<String, Object>> stockLive() {
        return view.snapshot();
    }
}