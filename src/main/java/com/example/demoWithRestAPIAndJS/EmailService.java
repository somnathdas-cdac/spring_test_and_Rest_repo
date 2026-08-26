package com.example.demoWithRestAPIAndJS;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class EmailService {
	
	
	 private static final Logger log = LoggerFactory.getLogger(EmailService.class);

    @Async // This annotation is for the asychnoronous Commounications
    public void sendEmail(String userEmail) {
        try {
            System.out.println("Email Sending work started here: " + Thread.currentThread().getName());
            
            log.info("Sending Email asynchronously Sending work started here:: {}", Thread.currentThread().getName());
            // Here do we implements Email Sending Logic (Suppose we took it will take 4 second)
            Thread.sleep(4000); 
            
            System.out.println("We Send email successfully " + userEmail);
            
            log.info("Sending Email asynchronously from  email Message Sender:: {}", userEmail);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
