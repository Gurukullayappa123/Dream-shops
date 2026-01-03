package com.DailyCodWork.Dream_shops.rabbitmq.RMQMessage;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/msg")
public class MessageController {

	@Autowired
	private RabbitmqProducer rabbitmqProducer;


    @GetMapping("/publish")
    public ResponseEntity<String> sendMessage(@RequestParam("msg") String msg){
        rabbitmqProducer.sendMessageRMQ(msg);
        return ResponseEntity.ok("message sent Successfullyyyyyy");
    }

}
