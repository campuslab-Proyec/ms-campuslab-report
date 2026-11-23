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

    private final LiveStockView view;

    public StockEventsConsumer(LiveStockView view) {
        this.view = view;
    }

    @Override
    public void onPartitionsAssigned(Map<TopicPartition, Long> assignments, ConsumerSeekCallback callback) {
        callback.seekToBeginning(assignments.keySet());
    }

    @KafkaListener(topics = "campuslab.catalog.events", groupId = "report-stock", concurrency = "3")
    public void onEvent(ConsumerRecord<String, String> record) {
        String code = record.key();
        if (code == null) {
            throw new IllegalArgumentException("El evento de stock no trae key (código del recurso)");
        }
        if (record.value() == null) {            // tombstone: el recurso se eliminó
            view.remove(code);
            log.info("[REPORT-STOCK] recurso {} eliminado", code);
            return;
        }
        ResourceEventDto e = ResourceEventDto.fromJson(record.value());
        view.upsert(code, e);
        log.info("[REPORT-STOCK] partition={} offset={} recurso={} stock={}",
                record.partition(), record.offset(), code, e.stock());
    }
}
