package com.training.springboot.kafka.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class KafkaConsumer {
    @KafkaListener(topics = "AnotherNewTopic", groupId = "group_id")
    public void consume(String message) {

        System.out.println("*************** start message ***************" );
        System.out.println("message = " + message);
        System.out.println("***************** end message ***************" );
    }
}
