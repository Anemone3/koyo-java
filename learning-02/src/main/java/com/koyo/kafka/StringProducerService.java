package com.koyo.kafka;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class StringProducerService {
    private final KafkaTemplate<String, String> kafkaTemplate;

    public StringProducerService(KafkaTemplate kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendMessage(String message) {
        kafkaTemplate.send("str-topic", message).whenComplete((result, ex) -> {
            if (ex != null) {
                // log.error("error trying to send message {}", ex.getMessage());
            }

            //log.info("Message sent succesfull: {}", result.getProducerRecord().value());
            //log.info("partition {}, offset {}", result.getRecordMetadata().partition(), result.getRecordMetadata().offset());
        });
    }
}
