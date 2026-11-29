package com.campuslab.ms_campuslab_report.Service;

import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Component;

@Component
public class LiveStockView {

<<<<<<< HEAD
    private final ConcurrentHashMap<String, ResourceEventDto> byCode = new ConcurrentHashMap<>();

    public void upsert(String code, ResourceEventDto event) {
=======
    private final ConcurrentHashMap<String, Map<String, Object>> byCode = new ConcurrentHashMap<>();

    public void upsert(String code, Map<String, Object> event) {
>>>>>>> 0fb064815b25bb4c96ae3baa8e5c8aecdd5fd103
        byCode.put(code, event);
    }

    public void remove(String code) {
        byCode.remove(code);
    }

<<<<<<< HEAD
    public Map<String, ResourceEventDto> snapshot() {
        return new TreeMap<>(byCode);
    }
}
=======
    public Map<String, Map<String, Object>> snapshot() {
        return new TreeMap<>(byCode);
    }
}
>>>>>>> 0fb064815b25bb4c96ae3baa8e5c8aecdd5fd103
