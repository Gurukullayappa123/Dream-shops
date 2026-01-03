package com.DailyCodWork.Dream_shops.rabbitmq;

import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
public class RabbitMqConfig {

    @Value("${rabbitmq.queue.product.name}")
    private String QUEUE_NAME;

    @Value("${rabbitmq.exchange.product.name}")
    private String EXCHANGE_NAME;

    @Value("${rabbitmq.routing_key.product.key}")
    private String ROUTING_KEY;


    @Primary
    @Bean("productQueue")
    public Queue queue_method() {
        return new Queue(QUEUE_NAME, true);
    }

    @Bean
    public DirectExchange exchange_method() {
        return new DirectExchange(EXCHANGE_NAME);
    }

    @Bean
    public Binding binding(@Qualifier("productQueue") Queue queue, DirectExchange exchange) {
        return BindingBuilder.bind(queue)
                .to(exchange)
                .with(ROUTING_KEY);
    }

    @Bean
    public Jackson2JsonMessageConverter jsonConverter() {
        return new Jackson2JsonMessageConverter();
    }

    @Bean
    public RabbitTemplate rabbitTemplate(ConnectionFactory connectionFactory,
                                         Jackson2JsonMessageConverter converter) {
        RabbitTemplate template = new RabbitTemplate(connectionFactory);
        template.setMessageConverter(converter);
        return template;
    }
}
