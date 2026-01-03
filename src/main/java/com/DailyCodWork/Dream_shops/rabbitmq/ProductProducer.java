package com.DailyCodWork.Dream_shops.rabbitmq;

import com.DailyCodWork.Dream_shops.model.Product;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class ProductProducer {


    @Value("${rabbitmq.exchange.product.name}")
    private String EXCHANGE_NAME;
    @Value("${rabbitmq.routing_key.product.key}")
    private String ROUTING_KEY;

	private final RabbitTemplate rabbitTemplate;

	ProductProducer(RabbitTemplate rabbitTemplate) {
		this.rabbitTemplate = rabbitTemplate;
	}

	public void sendMessage(Product product) {
		rabbitTemplate.convertAndSend(EXCHANGE_NAME,ROUTING_KEY, product);
		System.out.println("Product sent to RabbitMQ" + product);
	}

}
