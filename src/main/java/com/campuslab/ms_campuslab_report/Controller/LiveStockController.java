package com.campuslab.ms_campuslab_report.Controller;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.campuslab.ms_campuslab_report.Service.LiveStockView;
<<<<<<< HEAD
import com.campuslab.ms_campuslab_report.Service.ResourceEventDto;
=======
>>>>>>> 0fb064815b25bb4c96ae3baa8e5c8aecdd5fd103

@RestController
@RequestMapping("/api/report")
public class LiveStockController {

    private final LiveStockView view;

    public LiveStockController(LiveStockView view) {
        this.view = view;
    }

    @GetMapping("/stock-live")
<<<<<<< HEAD
    public Map<String, ResourceEventDto> stockLive() {
        return view.snapshot();
    }
}
=======
    public Map<String, Map<String, Object>> stockLive() {
        return view.snapshot();
    }
}
>>>>>>> 0fb064815b25bb4c96ae3baa8e5c8aecdd5fd103
