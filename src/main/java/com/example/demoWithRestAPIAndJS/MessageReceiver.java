
package com.example.demoWithRestAPIAndJS;




import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class MessageReceiver {
	
	private static final Logger log = LoggerFactory.getLogger(MessageReceiver.class);

    @RabbitListener(queues = RabbitMQConfig.QUEUE_NAME)
    public void receiveMessage(String message) {
        System.out.println("Received message asynchronously: " + message);
        log.info("Received message asynchronously print from Message Receiver: {}", message);
    }
}
