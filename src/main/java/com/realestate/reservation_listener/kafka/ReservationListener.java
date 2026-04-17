package com.realestate.reservation_listener.kafka;

import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class ReservationListener {

    @KafkaListener(topics = "reservation.created", groupId = "MyGroup")
    public void onReservationCreated(String message) {
        String[] parts = message.split("\\|");

        log.info("=== Reservation Created Event Received ===");
        log.info("Customer    : {}", parts[0]);
        log.info("Room        : {}", parts[1]);
        log.info("Area/Layout : {}", parts[2]);
        log.info("Price       : {}", parts[3]);
        log.info("Expire Date : {}", parts[4]);
        log.info("==========================================");
    }
}