package com.campuslab.ms_campuslab_report.Service;

import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Component;

@Component
public class LiveStockView {

    private final ConcurrentHashMap<String, Map<String, Object>> byCode = new ConcurrentHashMap<>();

    public void upsert(String code, Map<String, Object> event) {
        byCode.put(code, event);
    }

    public void remove(String code) {
        byCode.remove(code);
    }

    public Map<String, Map<String, Object>> snapshot() {
        return new TreeMap<>(byCode);
    }
}