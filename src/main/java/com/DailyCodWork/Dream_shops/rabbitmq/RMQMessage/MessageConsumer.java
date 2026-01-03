package com.DailyCodWork.Dream_shops.rabbitmq.RMQMessage;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class MessageConsumer {

//
//    private static final Logger LOGGER = LoggerFactory.getLogger(MessageConsumer.class);
//    @RabbitListener(queues = "${rabbit.queue.msg.name}")
//    public void receiveMessageRMQ(String message) {
//        LOGGER.info(String.format("Message received -> %s", message));
//
//    }
}
