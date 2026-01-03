package com.DailyCodWork.Dream_shops.rabbitmq.RMQMessage;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class RabbitmqProducer {

    @Value("${rabbit.exchange.msg.name}")
    private String exchange;

    @Value("${rabbit.key.msg}")
    private String routingKey;

    @Autowired
    private RabbitTemplate rabbitTemplate;

    private static final Logger LOGGER = LoggerFactory.getLogger(RabbitmqProducer.class);

    public void sendMessageRMQ(String message) {
        LOGGER.info("Sending message -> {}", message);
        rabbitTemplate.convertAndSend(exchange, routingKey, message);
    }
}
