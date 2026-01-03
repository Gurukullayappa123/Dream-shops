package com.DailyCodWork.Dream_shops.rabbitmq;

import com.DailyCodWork.Dream_shops.model.Product;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class ProductConsumer {



//
//    @RabbitListener(queues = "MSG_QUEUE_HI")
//    public void consume(Product product) {
//        System.out.println("Received product: " + product);
//    }

}
