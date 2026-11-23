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

    /** Al arrancar relee el topic completo (replay) para reconstruir el estado en memoria. */
    @Override
    public void onPartitionsAssigned(Map<TopicPartition, Long> assignments, ConsumerSeekCallback callback) {
        callback.seekToBeginning(assignments.keySet());
    }

    @KafkaListener(topics = "campuslab.bookings.events", groupId = "report-live", concurrency = "3")
    public void onEvent(ConsumerRecord<String, String> record) {
        BookingEventDto e = BookingEventDto.fromJson(record.value());
        stats.apply(e.bookingId(), e.status());
        log.info("[REPORT-LIVE] partition={} offset={} reserva={} estado={} -> totales={}",
                record.partition(), record.offset(), e.bookingId(), e.status(), stats.countsByStatus());
    }
}
