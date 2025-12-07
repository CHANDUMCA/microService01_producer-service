package com.sunrize.it.controller;

import org.springframework.jms.core.JmsTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sunrize.it.config.JmsConfig;

@RestController
@RequestMapping("api/messages")
public class MessageController {
	 private final JmsTemplate jmsTemplate;
	 public MessageController(JmsTemplate jmsTemplate) {
		 this.jmsTemplate=jmsTemplate;
	 }
	 
	  @PostMapping
	    public String sendMessage(@RequestBody String payload) {
	        jmsTemplate.convertAndSend(JmsConfig.DEMO_QUEUE, payload);
	        return "Message sent";
	    }
}
