package com.campuslab.ms_campuslab_report.Service;

import java.util.Map;

import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.apache.kafka.common.TopicPartition;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.listener.ConsumerSeekAware;
import org.springframework.stereotype.Component;

@Component
public class StockEventsConsumer implements ConsumerSeekAware {

    private static final Logger log = LoggerFactory.getLogger(StockEventsConsumer.class);
<<<<<<< HEAD

=======
>>>>>>> 0fb064815b25bb4c96ae3baa8e5c8aecdd5fd103
    private final LiveStockView view;

    public StockEventsConsumer(LiveStockView view) {
        this.view = view;
    }

    @Override
    public void onPartitionsAssigned(Map<TopicPartition, Long> assignments, ConsumerSeekCallback callback) {
        callback.seekToBeginning(assignments.keySet());
    }

<<<<<<< HEAD
    @KafkaListener(topics = "campuslab.catalog.events", groupId = "report-stock", concurrency = "3")
=======
    @KafkaListener(topics = "campuslab.catalog.events", groupId = "reportstock")
>>>>>>> 0fb064815b25bb4c96ae3baa8e5c8aecdd5fd103
    public void onEvent(ConsumerRecord<String, String> record) {
        String code = record.key();
        if (code == null) {
            throw new IllegalArgumentException("El evento de stock no trae key (código del recurso)");
        }
<<<<<<< HEAD
        if (record.value() == null) {            // tombstone: el recurso se eliminó
=======

        if (record.value() == null) { // Tombstone: el recurso se eliminó
>>>>>>> 0fb064815b25bb4c96ae3baa8e5c8aecdd5fd103
            view.remove(code);
            log.info("[REPORT-STOCK] recurso {} eliminado", code);
            return;
        }
<<<<<<< HEAD
        ResourceEventDto e = ResourceEventDto.fromJson(record.value());
        view.upsert(code, e);
        log.info("[REPORT-STOCK] partition={} offset={} recurso={} stock={}",
                record.partition(), record.offset(), code, e.stock());
    }
}
=======

        Map<String, Object> event;
        try {
            event = JsonUtil.parse(record.value());
        } catch (RuntimeException e) {
            throw new IllegalArgumentException("El evento no es JSON válido: " + e.getMessage());
        }

        view.upsert(code, event);
        log.info("[REPORT-STOCK] partition={} offset={} recurso={} stock={}",
                record.partition(), 
                record.offset(), 
                code,
                event.get("stock"));
    }
}
>>>>>>> 0fb064815b25bb4c96ae3baa8e5c8aecdd5fd103
