package com.DailyCodWork.Dream_shops.rabbitmq.RMQMessage;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitmqConfigMSG {

    @Value("${rabbit.queue.msg.name}")
    private String queueName;

    @Value("${rabbit.exchange.msg.name}")
    private String exchangeName;

    @Value("${rabbit.key.msg}")
    private String routingKey;

    @Bean
    public Queue queue() {
        return new Queue(queueName, true);
    }

    @Bean
    public TopicExchange exchange() {
        return new TopicExchange(exchangeName);
    }

    @Bean
    public Binding bind(Queue queues, TopicExchange exchanges) {
        return BindingBuilder
                .bind(queues)
                .to(exchanges)
                .with(routingKey);
    }
}
