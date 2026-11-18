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
public class BookingEventsConsumer implements ConsumerSeekAware {

    private static final Logger log = LoggerFactory.getLogger(BookingEventsConsumer.class);

    private final LiveBookingStats stats;

    public BookingEventsConsumer(LiveBookingStats stats) {
        this.stats = stats;
    }

    @Override
    public void onPartitionsAssigned(Map<TopicPartition, Long> assignments, ConsumerSeekCallback callback) {
        callback.seekToBeginning(assignments.keySet());
    }

    @KafkaListener(topics = "campuslab.bookings.events", groupId = "report-live")
    public void onEvent(ConsumerRecord<String, String> record) {
        Map<String, Object> event;
        try {
            event = JsonUtil.parse(record.value());
        } catch (RuntimeException e) {
            throw new IllegalArgumentException("El evento no es JSON válido: " + e.getMessage());
        }
        Object bookingId = event.get("bookingId");
        Object status = event.get("status");
        if (bookingId == null || status == null) {
            throw new IllegalArgumentException("Al evento le falta bookingId o status");
        }
        stats.apply(String.valueOf(bookingId), String.valueOf(status));
        log.info("[REPORT-LIVE] partition={} offset={} reserva={} estado={} -> totales={}",
                record.partition(), record.offset(), bookingId, status, stats.countsByStatus());
    }
}