package com.example.demoWithRestAPIAndJS;



import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class MessageSender {
	
    private static final Logger log = LoggerFactory.getLogger(MessageSender.class);

    @Autowired
    private RabbitTemplate rabbitTemplate;
    
    @Scheduled(fixedRate = 10000)
    public void sendPeriodicMessage() {
        String timestamp = LocalDateTime.now().toString();
        String messageU = "Automated test message sent at----2: " + timestamp;
        
        // This call is completely fine
        this.sendMessage(messageU); 
    }

    // !!! FIX: REMOVE @Autowired FROM THIS POSITION !!!
    // @Autowired <--- REMOVE OR DELETE THIS LINE ENTIRELY
    public void sendMessage(String message) {
        System.out.println("Sending message asynchronously: " + message);
        log.info("Sending message asynchronously from Message Sender: {}", message);
        
        rabbitTemplate.convertAndSend(RabbitMQConfig.EXCHANGE_NAME, RabbitMQConfig.ROUTING_KEY, message);
    }
}
